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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sz implements oz6 {
    public final MediaCodec a;
    public final vz b;
    public final qz6 c;
    public final jv6 d;
    public boolean e;
    public byte f = 0;

    public sz(MediaCodec mediaCodec, HandlerThread handlerThread, qz6 qz6Var, jv6 jv6Var) {
        this.a = mediaCodec;
        this.b = new vz(handlerThread);
        this.c = qz6Var;
        this.d = jv6Var;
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
        jv6 jv6Var;
        vz vzVar = this.b;
        HandlerThread handlerThread = vzVar.b;
        v2h.q(vzVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(vzVar, handler);
        vzVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (jv6Var = this.d) != null) {
            jv6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override // oz6
    public final void c(int i, y83 y83Var, long j, int i2) {
        this.c.c(i, y83Var, j, i2);
    }

    @Override // oz6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.l++;
            Handler handler = vzVar.c;
            String str = ufe.a;
            handler.post(new b1(vzVar, (byte) 29));
        }
        this.a.start();
    }

    @Override // oz6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // oz6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // oz6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            mediaFormat = vzVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // oz6
    public final void h(int i, int i2, int i3, long j) {
        this.c.h(i, i2, i3, j);
    }

    @Override // oz6
    public final void i(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // oz6
    public final void j() {
        this.a.detachOutputSurface();
    }

    @Override // oz6
    public final void k(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // oz6
    public final int l() {
        this.c.d1();
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.b();
            int i = -1;
            if (vzVar.l > 0 || vzVar.m) {
                return -1;
            }
            pp ppVar = vzVar.d;
            int i2 = ppVar.c;
            int i3 = ppVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = ppVar.b[i2];
                ppVar.c = (i2 + 1) & ppVar.e;
            }
            return i;
        }
    }

    @Override // oz6
    public final int m(MediaCodec.BufferInfo bufferInfo) {
        this.c.d1();
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.b();
            if (vzVar.l > 0 || vzVar.m) {
                return -1;
            }
            pp ppVar = vzVar.e;
            int i = ppVar.c;
            int i2 = ppVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = ppVar.b[i];
            ppVar.c = (i + 1) & ppVar.e;
            if (i3 >= 0) {
                vzVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) vzVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                vzVar.h = (MediaFormat) vzVar.g.remove();
            }
            return i3;
        }
    }

    @Override // oz6
    public final boolean n(gk3 gk3Var) {
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.o = gk3Var;
        }
        return true;
    }

    @Override // oz6
    public final void o(vtd vtdVar) {
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.b();
            this.c.d1();
            vtdVar.run();
        }
    }

    @Override // oz6
    public final void p(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // oz6
    public final void q(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // oz6
    public final void r(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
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
    @Override // oz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        jv6 jv6Var;
        jv6 jv6Var2;
        jv6 jv6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                vz vzVar = this.b;
                synchronized (vzVar.a) {
                    try {
                        vzVar.m = true;
                        vzVar.b.quit();
                        vzVar.a();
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
                if (i >= 35 && (jv6Var3 = this.d) != null) {
                    jv6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    jv6Var = this.d;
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
                    if (i2 >= 35 && (jv6Var2 = this.d) != null) {
                        jv6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        jv6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // oz6
    public final void s(f07 f07Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new pz(this, f07Var, (byte) 0), handler);
    }

    @Override // oz6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }

    @Override // oz6
    public final void t(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
