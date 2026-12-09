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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class py implements fs6 {
    public final MediaCodec a;
    public final sy b;
    public final hs6 c;
    public final co6 d;
    public boolean e;
    public byte f = 0;

    public py(MediaCodec mediaCodec, HandlerThread handlerThread, hs6 hs6Var, co6 co6Var) {
        this.a = mediaCodec;
        this.b = new sy(handlerThread);
        this.c = hs6Var;
        this.d = co6Var;
    }

    public static String o(int i, String str) {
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

    @Override // fs6
    public final void a(int i, p63 p63Var, long j, int i2) {
        this.c.a(i, p63Var, j, i2);
    }

    @Override // fs6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // fs6
    public final boolean c(cv4 cv4Var) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.o = cv4Var;
        }
        return true;
    }

    @Override // fs6
    public final void d(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // fs6
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override // fs6
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // fs6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.l++;
            Handler handler = syVar.c;
            String str = wkc.a;
            handler.post(new c1(syVar, (byte) 28));
        }
        this.a.start();
    }

    @Override // fs6
    public final int g() {
        this.c.d();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            int i = -1;
            if (syVar.l > 0 || syVar.m) {
                return -1;
            }
            po poVar = syVar.d;
            int i2 = poVar.c;
            int i3 = poVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = poVar.b[i2];
                poVar.c = (i2 + 1) & poVar.e;
            }
            return i;
        }
    }

    @Override // fs6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // fs6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // fs6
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

    @Override // fs6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        this.c.d();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            if (syVar.l > 0 || syVar.m) {
                return -1;
            }
            po poVar = syVar.e;
            int i = poVar.c;
            int i2 = poVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = poVar.b[i];
            poVar.c = (i + 1) & poVar.e;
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

    @Override // fs6
    public final void i(xzb xzbVar) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            this.c.d();
            xzbVar.run();
        }
    }

    @Override // fs6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // fs6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // fs6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // fs6
    public final void m(ws6 ws6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, ws6Var, (byte) 0), handler);
    }

    @Override // fs6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        co6 co6Var;
        sy syVar = this.b;
        HandlerThread handlerThread = syVar.b;
        p5f.p(syVar.c == null);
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
        if (Build.VERSION.SDK_INT >= 35 && (co6Var = this.d) != null) {
            co6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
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
    @Override // fs6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        co6 co6Var;
        co6 co6Var2;
        co6 co6Var3;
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
                if (i >= 35 && (co6Var3 = this.d) != null) {
                    co6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    co6Var = this.d;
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
                    if (i2 >= 35 && (co6Var2 = this.d) != null) {
                        co6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        co6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // fs6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
