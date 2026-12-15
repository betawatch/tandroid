// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class py implements zs6 {
    public final MediaCodec a;
    public final sy b;
    public final bt6 c;
    public final xo6 d;
    public boolean e;
    public byte f = 0;

    public py(MediaCodec mediaCodec, HandlerThread handlerThread, bt6 bt6Var, xo6 xo6Var) {
        this.a = mediaCodec;
        this.b = new sy(handlerThread);
        this.c = bt6Var;
        this.d = xo6Var;
    }

    public static String a(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    public final void b(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        xo6 xo6Var;
        sy syVar = this.b;
        HandlerThread handlerThread = syVar.b;
        a7f.p(syVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(syVar, handler);
        syVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (xo6Var = this.d) != null) {
            xo6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override // zs6
    public final void e(int i, b73 b73Var, long j, int i2) {
        this.c.e(i, b73Var, j, i2);
    }

    @Override // zs6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.l++;
            Handler handler = syVar.c;
            String str = gmc.a;
            handler.post(new c1(syVar, (byte) 27));
        }
        this.a.start();
    }

    @Override // zs6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // zs6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // zs6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        sy syVar = this.b;
        synchronized (syVar.a) {
            mediaFormat = syVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // zs6
    public final void j(int i, int i2, int i3, long j) {
        this.c.j(i, i2, i3, j);
    }

    @Override // zs6
    public final void k(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // zs6
    public final void l() {
        this.a.detachOutputSurface();
    }

    @Override // zs6
    public final void m(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // zs6
    public final int n() {
        this.c.W0();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            int i = -1;
            if (syVar.l > 0 || syVar.m) {
                return -1;
            }
            qo qoVar = syVar.d;
            int i2 = qoVar.c;
            int i3 = qoVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = qoVar.b[i2];
                qoVar.c = (i2 + 1) & qoVar.e;
            }
            return i;
        }
    }

    @Override // zs6
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        this.c.W0();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            if (syVar.l > 0 || syVar.m) {
                return -1;
            }
            qo qoVar = syVar.e;
            int i = qoVar.c;
            int i2 = qoVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = qoVar.b[i];
            qoVar.c = (i + 1) & qoVar.e;
            if (i3 >= 0) {
                syVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) syVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                syVar.h = (MediaFormat) syVar.g.remove();
            }
            return i3;
        }
    }

    @Override // zs6
    public final boolean p(t64 t64Var) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.o = t64Var;
        }
        return true;
    }

    @Override // zs6
    public final void q(j1c j1cVar) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            this.c.W0();
            j1cVar.run();
        }
    }

    @Override // zs6
    public final void r(int i) {
        this.a.setVideoScalingMode(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0051, code lost:
    
        if (r1 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        r1.c(r7.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x007f, code lost:
    
        if (r1 != null) goto L51;
     */
    @Override // zs6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        xo6 xo6Var;
        xo6 xo6Var2;
        xo6 xo6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                sy syVar = this.b;
                synchronized (syVar.a) {
                    try {
                        syVar.m = true;
                        syVar.b.quit();
                        syVar.a();
                    } finally {
                    }
                }
            }
            this.f = (byte) 2;
            if (this.e) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
                if (i >= 35 && (xo6Var3 = this.d) != null) {
                    xo6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    xo6Var = this.d;
                }
                this.a.release();
                this.e = true;
                throw th;
            }
        } catch (Throwable th2) {
            if (!this.e) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                    if (i2 >= 35 && (xo6Var2 = this.d) != null) {
                        xo6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        xo6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // zs6
    public final void s(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // zs6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }

    @Override // zs6
    public final void t(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // zs6
    public final void u(qt6 qt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, qt6Var, (byte) 0), handler);
    }

    @Override // zs6
    public final void v(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
