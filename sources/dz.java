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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dz implements et6 {
    public final MediaCodec a;
    public final gz b;
    public final gt6 c;
    public final dp6 d;
    public boolean e;
    public byte f = 0;

    public dz(MediaCodec mediaCodec, HandlerThread handlerThread, gt6 gt6Var, dp6 dp6Var) {
        this.a = mediaCodec;
        this.b = new gz(handlerThread);
        this.c = gt6Var;
        this.d = dp6Var;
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
        dp6 dp6Var;
        gz gzVar = this.b;
        HandlerThread handlerThread = gzVar.b;
        evh.q(gzVar.c == null);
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
        if (Build.VERSION.SDK_INT >= 35 && (dp6Var = this.d) != null) {
            dp6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override // et6
    public final void d(int i, d63 d63Var, long j, int i2) {
        this.c.d(i, d63Var, j, i2);
    }

    @Override // et6
    public final void e(int i, int i2, int i3, long j) {
        this.c.e(i, i2, i3, j);
    }

    @Override // et6
    public final void f(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // et6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.l++;
            Handler handler = gzVar.c;
            String str = t7f.a;
            handler.post(new b1(gzVar, (byte) 29));
        }
        this.a.start();
    }

    @Override // et6
    public final void g() {
        this.a.detachOutputSurface();
    }

    @Override // et6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // et6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // et6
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

    @Override // et6
    public final boolean h(ae3 ae3Var) {
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.o = ae3Var;
        }
        return true;
    }

    @Override // et6
    public final void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // et6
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

    @Override // et6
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

    @Override // et6
    public final void l(kme kmeVar) {
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.b();
            this.c.B0();
            kmeVar.run();
        }
    }

    @Override // et6
    public final void m(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // et6
    public final void n(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // et6
    public final void o(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // et6
    public final void p(vt6 vt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new az(this, vt6Var, (byte) 0), handler);
    }

    @Override // et6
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
    @Override // et6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        dp6 dp6Var;
        dp6 dp6Var2;
        dp6 dp6Var3;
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
                if (i >= 35 && (dp6Var3 = this.d) != null) {
                    dp6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    dp6Var = this.d;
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
                    if (i2 >= 35 && (dp6Var2 = this.d) != null) {
                        dp6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        dp6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // et6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
