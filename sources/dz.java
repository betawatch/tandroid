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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dz implements lu6 {
    public final MediaCodec a;
    public final gz b;
    public final nu6 c;
    public final yp6 d;
    public boolean e;
    public byte f = 0;

    public dz(MediaCodec mediaCodec, HandlerThread handlerThread, nu6 nu6Var, yp6 yp6Var) {
        this.a = mediaCodec;
        this.b = new gz(handlerThread);
        this.c = nu6Var;
        this.d = yp6Var;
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
        yp6 yp6Var;
        gz gzVar = this.b;
        HandlerThread handlerThread = gzVar.b;
        wyh.q(gzVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(gzVar, handler);
        gzVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (yp6Var = this.d) != null) {
            yp6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override // lu6
    public final void d(int i, e63 e63Var, long j, int i2) {
        this.c.d(i, e63Var, j, i2);
    }

    @Override // lu6
    public final void e(int i, int i2, int i3, long j) {
        this.c.e(i, i2, i3, j);
    }

    @Override // lu6
    public final void f(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // lu6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.l++;
            Handler handler = gzVar.c;
            String str = lbf.a;
            handler.post(new b1(gzVar, (byte) 29));
        }
        this.a.start();
    }

    @Override // lu6
    public final void g() {
        this.a.detachOutputSurface();
    }

    @Override // lu6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // lu6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // lu6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            mediaFormat = gzVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // lu6
    public final boolean h(be3 be3Var) {
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.o = be3Var;
        }
        return true;
    }

    @Override // lu6
    public final void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // lu6
    public final int j() {
        this.c.B0();
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.b();
            int i = -1;
            if (gzVar.l > 0 || gzVar.m) {
                return -1;
            }
            cp cpVar = gzVar.d;
            int i2 = cpVar.c;
            int i3 = cpVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = cpVar.b[i2];
                cpVar.c = (i2 + 1) & cpVar.e;
            }
            return i;
        }
    }

    @Override // lu6
    public final int k(MediaCodec.BufferInfo bufferInfo) {
        this.c.B0();
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.b();
            if (gzVar.l > 0 || gzVar.m) {
                return -1;
            }
            cp cpVar = gzVar.e;
            int i = cpVar.c;
            int i2 = cpVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = cpVar.b[i];
            cpVar.c = (i + 1) & cpVar.e;
            if (i3 >= 0) {
                gzVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) gzVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                gzVar.h = (MediaFormat) gzVar.g.remove();
            }
            return i3;
        }
    }

    @Override // lu6
    public final void l(ipe ipeVar) {
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.b();
            this.c.B0();
            ipeVar.run();
        }
    }

    @Override // lu6
    public final void m(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // lu6
    public final void n(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // lu6
    public final void o(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // lu6
    public final void p(cv6 cv6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new az(this, cv6Var, (byte) 0), handler);
    }

    @Override // lu6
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
    @Override // lu6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        yp6 yp6Var;
        yp6 yp6Var2;
        yp6 yp6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                gz gzVar = this.b;
                synchronized (gzVar.a) {
                    try {
                        gzVar.m = true;
                        gzVar.b.quit();
                        gzVar.a();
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
                if (i >= 35 && (yp6Var3 = this.d) != null) {
                    yp6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    yp6Var = this.d;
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
                    if (i2 >= 35 && (yp6Var2 = this.d) != null) {
                        yp6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        yp6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // lu6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
