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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rx implements qo6 {
    public final MediaCodec a;
    public final ux b;
    public final so6 c;
    public final ok6 d;
    public boolean e;
    public byte f = 0;

    public rx(MediaCodec mediaCodec, HandlerThread handlerThread, so6 so6Var, ok6 ok6Var) {
        this.a = mediaCodec;
        this.b = new ux(handlerThread);
        this.c = so6Var;
        this.d = ok6Var;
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

    @Override // qo6
    public final void a(int i, r43 r43Var, long j, int i2) {
        this.c.a(i, r43Var, j, i2);
    }

    @Override // qo6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // qo6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // qo6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // qo6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // qo6
    public final int f() {
        this.c.c();
        ux uxVar = this.b;
        synchronized (uxVar.a) {
            uxVar.b();
            int i = -1;
            if (uxVar.l > 0 || uxVar.m) {
                return -1;
            }
            pn pnVar = uxVar.d;
            int i2 = pnVar.c;
            int i3 = pnVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = pnVar.b[i2];
                pnVar.c = (i2 + 1) & pnVar.e;
            }
            return i;
        }
    }

    @Override // qo6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        ux uxVar = this.b;
        synchronized (uxVar.a) {
            uxVar.l++;
            Handler handler = uxVar.c;
            String str = egc.a;
            handler.post(new c1(uxVar, (byte) 26));
        }
        this.a.start();
    }

    @Override // qo6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        this.c.c();
        ux uxVar = this.b;
        synchronized (uxVar.a) {
            uxVar.b();
            if (uxVar.l > 0 || uxVar.m) {
                return -1;
            }
            pn pnVar = uxVar.e;
            int i = pnVar.c;
            int i2 = pnVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = pnVar.b[i];
            pnVar.c = (i + 1) & pnVar.e;
            if (i3 >= 0) {
                uxVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) uxVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                uxVar.h = (MediaFormat) uxVar.g.remove();
            }
            return i3;
        }
    }

    @Override // qo6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // qo6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // qo6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        ux uxVar = this.b;
        synchronized (uxVar.a) {
            mediaFormat = uxVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // qo6
    public final boolean h(h44 h44Var) {
        ux uxVar = this.b;
        synchronized (uxVar.a) {
            uxVar.o = h44Var;
        }
        return true;
    }

    @Override // qo6
    public final void i(gvb gvbVar) {
        ux uxVar = this.b;
        synchronized (uxVar.a) {
            uxVar.b();
            this.c.c();
            gvbVar.run();
        }
    }

    @Override // qo6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // qo6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // qo6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // qo6
    public final void m(ip6 ip6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ox(this, ip6Var, (byte) 0), handler);
    }

    @Override // qo6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        ok6 ok6Var;
        ux uxVar = this.b;
        HandlerThread handlerThread = uxVar.b;
        u0f.p(uxVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(uxVar, handler);
        uxVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (ok6Var = this.d) != null) {
            ok6Var.a(mediaCodec);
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
    @Override // qo6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        ok6 ok6Var;
        ok6 ok6Var2;
        ok6 ok6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                ux uxVar = this.b;
                synchronized (uxVar.a) {
                    try {
                        uxVar.m = true;
                        uxVar.b.quit();
                        uxVar.a();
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
                if (i >= 35 && (ok6Var3 = this.d) != null) {
                    ok6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    ok6Var = this.d;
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
                    if (i2 >= 35 && (ok6Var2 = this.d) != null) {
                        ok6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        ok6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // qo6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
