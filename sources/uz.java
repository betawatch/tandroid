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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uz implements k07 {
    public final MediaCodec a;
    public final xz b;
    public final m07 c;
    public final sv6 d;
    public boolean e;
    public byte f = 0;

    public uz(MediaCodec mediaCodec, HandlerThread handlerThread, m07 m07Var, sv6 sv6Var) {
        this.a = mediaCodec;
        this.b = new xz(handlerThread);
        this.c = m07Var;
        this.d = sv6Var;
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
        sv6 sv6Var;
        xz xzVar = this.b;
        HandlerThread handlerThread = xzVar.b;
        alf.q(xzVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(xzVar, handler);
        xzVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (sv6Var = this.d) != null) {
            sv6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override // k07
    public final void c(int i, i93 i93Var, long j, int i2) {
        this.c.c(i, i93Var, j, i2);
    }

    @Override // k07
    public final void e(int i, int i2, int i3, long j) {
        this.c.e(i, i2, i3, j);
    }

    @Override // k07
    public final void f(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // k07
    public final void flush() {
        this.c.flush();
        this.a.flush();
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.l++;
            Handler handler = xzVar.c;
            String str = ayc.a;
            handler.post(new b1(xzVar, (byte) 29));
        }
        this.a.start();
    }

    @Override // k07
    public final void g() {
        this.a.detachOutputSurface();
    }

    @Override // k07
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // k07
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // k07
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            mediaFormat = xzVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // k07
    public final boolean h(oo4 oo4Var) {
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.o = oo4Var;
        }
        return true;
    }

    @Override // k07
    public final void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // k07
    public final int j() {
        this.c.i1();
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.b();
            int i = -1;
            if (xzVar.l > 0 || xzVar.m) {
                return -1;
            }
            rp rpVar = xzVar.d;
            int i2 = rpVar.c;
            int i3 = rpVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = rpVar.b[i2];
                rpVar.c = (i2 + 1) & rpVar.e;
            }
            return i;
        }
    }

    @Override // k07
    public final int k(MediaCodec.BufferInfo bufferInfo) {
        this.c.i1();
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.b();
            if (xzVar.l > 0 || xzVar.m) {
                return -1;
            }
            rp rpVar = xzVar.e;
            int i = rpVar.c;
            int i2 = rpVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = rpVar.b[i];
            rpVar.c = (i + 1) & rpVar.e;
            if (i3 >= 0) {
                xzVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) xzVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                xzVar.h = (MediaFormat) xzVar.g.remove();
            }
            return i3;
        }
    }

    @Override // k07
    public final void l(bcc bccVar) {
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.b();
            this.c.i1();
            bccVar.run();
        }
    }

    @Override // k07
    public final void m(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // k07
    public final void n(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // k07
    public final void o(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // k07
    public final void p(b17 b17Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new rz(this, b17Var, (byte) 0), handler);
    }

    @Override // k07
    public final void q(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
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
    @Override // k07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        sv6 sv6Var;
        sv6 sv6Var2;
        sv6 sv6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                xz xzVar = this.b;
                synchronized (xzVar.a) {
                    try {
                        xzVar.m = true;
                        xzVar.b.quit();
                        xzVar.a();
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
                if (i >= 35 && (sv6Var3 = this.d) != null) {
                    sv6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    sv6Var = this.d;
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
                    if (i2 >= 35 && (sv6Var2 = this.d) != null) {
                        sv6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        sv6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // k07
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
