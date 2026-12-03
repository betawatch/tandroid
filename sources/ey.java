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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ey implements hq6 {
    public final MediaCodec a;
    public final hy b;
    public final jq6 c;
    public final fm6 d;
    public boolean e;
    public byte f = 0;

    public ey(MediaCodec mediaCodec, HandlerThread handlerThread, jq6 jq6Var, fm6 fm6Var) {
        this.a = mediaCodec;
        this.b = new hy(handlerThread);
        this.c = jq6Var;
        this.d = fm6Var;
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

    @Override // hq6
    public final void a(int i, f63 f63Var, long j, int i2) {
        this.c.a(i, f63Var, j, i2);
    }

    @Override // hq6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // hq6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // hq6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // hq6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // hq6
    public final int f() {
        this.c.c();
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.b();
            int i = -1;
            if (hyVar.l > 0 || hyVar.m) {
                return -1;
            }
            bo boVar = hyVar.d;
            int i2 = boVar.c;
            int i3 = boVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = boVar.b[i2];
                boVar.c = (i2 + 1) & boVar.e;
            }
            return i;
        }
    }

    @Override // hq6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.l++;
            Handler handler = hyVar.c;
            String str = gic.a;
            handler.post(new c1(hyVar, (byte) 26));
        }
        this.a.start();
    }

    @Override // hq6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        this.c.c();
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.b();
            if (hyVar.l > 0 || hyVar.m) {
                return -1;
            }
            bo boVar = hyVar.e;
            int i = boVar.c;
            int i2 = boVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = boVar.b[i];
            boVar.c = (i + 1) & boVar.e;
            if (i3 >= 0) {
                hyVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) hyVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                hyVar.h = (MediaFormat) hyVar.g.remove();
            }
            return i3;
        }
    }

    @Override // hq6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // hq6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // hq6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            mediaFormat = hyVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // hq6
    public final void h(fxb fxbVar) {
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.b();
            this.c.c();
            fxbVar.run();
        }
    }

    @Override // hq6
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // hq6
    public final boolean j(zo3 zo3Var) {
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.o = zo3Var;
        }
        return true;
    }

    @Override // hq6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // hq6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // hq6
    public final void m(yq6 yq6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ay(this, yq6Var, (byte) 0), handler);
    }

    @Override // hq6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        fm6 fm6Var;
        hy hyVar = this.b;
        HandlerThread handlerThread = hyVar.b;
        v2f.p(hyVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(hyVar, handler);
        hyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (fm6Var = this.d) != null) {
            fm6Var.a(mediaCodec);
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
    @Override // hq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        fm6 fm6Var;
        fm6 fm6Var2;
        fm6 fm6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                hy hyVar = this.b;
                synchronized (hyVar.a) {
                    try {
                        hyVar.m = true;
                        hyVar.b.quit();
                        hyVar.a();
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
                if (i >= 35 && (fm6Var3 = this.d) != null) {
                    fm6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    fm6Var = this.d;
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
                    if (i2 >= 35 && (fm6Var2 = this.d) != null) {
                        fm6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        fm6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // hq6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
