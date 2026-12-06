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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ky implements ar6 {
    public final MediaCodec a;
    public final ny b;
    public final cr6 c;
    public final wm6 d;
    public boolean e;
    public byte f = 0;

    public ky(MediaCodec mediaCodec, HandlerThread handlerThread, cr6 cr6Var, wm6 wm6Var) {
        this.a = mediaCodec;
        this.b = new ny(handlerThread);
        this.c = cr6Var;
        this.d = wm6Var;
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

    @Override // ar6
    public final void a(int i, j63 j63Var, long j, int i2) {
        this.c.a(i, j63Var, j, i2);
    }

    @Override // ar6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // ar6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // ar6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // ar6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // ar6
    public final int f() {
        this.c.c();
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.b();
            int i = -1;
            if (nyVar.l > 0 || nyVar.m) {
                return -1;
            }
            io ioVar = nyVar.d;
            int i2 = ioVar.c;
            int i3 = ioVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = ioVar.b[i2];
                ioVar.c = (i2 + 1) & ioVar.e;
            }
            return i;
        }
    }

    @Override // ar6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.l++;
            Handler handler = nyVar.c;
            String str = dkc.a;
            handler.post(new c1(nyVar, (byte) 26));
        }
        this.a.start();
    }

    @Override // ar6
    public final boolean g(pm4 pm4Var) {
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.o = pm4Var;
        }
        return true;
    }

    @Override // ar6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // ar6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // ar6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            mediaFormat = nyVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // ar6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        this.c.c();
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.b();
            if (nyVar.l > 0 || nyVar.m) {
                return -1;
            }
            io ioVar = nyVar.e;
            int i = ioVar.c;
            int i2 = ioVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = ioVar.b[i];
            ioVar.c = (i + 1) & ioVar.e;
            if (i3 >= 0) {
                nyVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) nyVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                nyVar.h = (MediaFormat) nyVar.g.remove();
            }
            return i3;
        }
    }

    @Override // ar6
    public final void i(dzb dzbVar) {
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.b();
            this.c.c();
            dzbVar.run();
        }
    }

    @Override // ar6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // ar6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // ar6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // ar6
    public final void m(rr6 rr6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new hy(this, rr6Var, (byte) 0), handler);
    }

    @Override // ar6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        wm6 wm6Var;
        ny nyVar = this.b;
        HandlerThread handlerThread = nyVar.b;
        u4f.p(nyVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(nyVar, handler);
        nyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (wm6Var = this.d) != null) {
            wm6Var.a(mediaCodec);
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
    @Override // ar6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        wm6 wm6Var;
        wm6 wm6Var2;
        wm6 wm6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                ny nyVar = this.b;
                synchronized (nyVar.a) {
                    try {
                        nyVar.m = true;
                        nyVar.b.quit();
                        nyVar.a();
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
                if (i >= 35 && (wm6Var3 = this.d) != null) {
                    wm6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    wm6Var = this.d;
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
                    if (i2 >= 35 && (wm6Var2 = this.d) != null) {
                        wm6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        wm6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // ar6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
