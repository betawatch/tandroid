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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fy implements uq6 {
    public final MediaCodec a;
    public final iy b;
    public final wq6 c;
    public final rm6 d;
    public boolean e;
    public byte f = 0;

    public fy(MediaCodec mediaCodec, HandlerThread handlerThread, wq6 wq6Var, rm6 rm6Var) {
        this.a = mediaCodec;
        this.b = new iy(handlerThread);
        this.c = wq6Var;
        this.d = rm6Var;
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

    @Override // uq6
    public final void a(int i, f63 f63Var, long j, int i2) {
        this.c.a(i, f63Var, j, i2);
    }

    @Override // uq6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // uq6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // uq6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // uq6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // uq6
    public final int f() {
        this.c.c();
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.b();
            int i = -1;
            if (iyVar.l > 0 || iyVar.m) {
                return -1;
            }
            co coVar = iyVar.d;
            int i2 = coVar.c;
            int i3 = coVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = coVar.b[i2];
                coVar.c = (i2 + 1) & coVar.e;
            }
            return i;
        }
    }

    @Override // uq6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.l++;
            Handler handler = iyVar.c;
            String str = wjc.a;
            handler.post(new c1(iyVar, (byte) 26));
        }
        this.a.start();
    }

    @Override // uq6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        this.c.c();
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.b();
            if (iyVar.l > 0 || iyVar.m) {
                return -1;
            }
            co coVar = iyVar.e;
            int i = coVar.c;
            int i2 = coVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = coVar.b[i];
            coVar.c = (i + 1) & coVar.e;
            if (i3 >= 0) {
                iyVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) iyVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                iyVar.h = (MediaFormat) iyVar.g.remove();
            }
            return i3;
        }
    }

    @Override // uq6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // uq6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // uq6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            mediaFormat = iyVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // uq6
    public final void h(wyb wybVar) {
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.b();
            this.c.c();
            wybVar.run();
        }
    }

    @Override // uq6
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // uq6
    public final boolean j(ap3 ap3Var) {
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.o = ap3Var;
        }
        return true;
    }

    @Override // uq6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // uq6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // uq6
    public final void m(lr6 lr6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new cy(this, lr6Var, (byte) 0), handler);
    }

    @Override // uq6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        rm6 rm6Var;
        iy iyVar = this.b;
        HandlerThread handlerThread = iyVar.b;
        q4f.p(iyVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(iyVar, handler);
        iyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (rm6Var = this.d) != null) {
            rm6Var.a(mediaCodec);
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
    @Override // uq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        rm6 rm6Var;
        rm6 rm6Var2;
        rm6 rm6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                iy iyVar = this.b;
                synchronized (iyVar.a) {
                    try {
                        iyVar.m = true;
                        iyVar.b.quit();
                        iyVar.a();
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
                if (i >= 35 && (rm6Var3 = this.d) != null) {
                    rm6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    rm6Var = this.d;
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
                    if (i2 >= 35 && (rm6Var2 = this.d) != null) {
                        rm6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        rm6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // uq6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
