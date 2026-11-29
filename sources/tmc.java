// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.Iterator;
import org.webrtc.EglBase;
import org.webrtc.GlTextureFrameBuffer;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class tmc implements VideoSink {
    public VideoFrame E;
    public final Object F;
    public float G;
    public boolean H;
    public int I;
    public final GlTextureFrameBuffer J;
    public final smc K;
    public final smc L;
    public boolean a;
    public final String b;
    public final Object c;
    public d1 d;
    public final ArrayList e;
    public final Object f;
    public long h;
    public long n;
    public pmc r;
    public final qpc s;
    public qnc w;
    public final Matrix x;
    public final Object y;

    public tmc(String str) {
        qpc qpcVar = new qpc();
        this.c = new Object();
        this.e = new ArrayList();
        this.f = new Object();
        this.x = new Matrix();
        this.y = new Object();
        this.F = new Object();
        this.J = new GlTextureFrameBuffer(6408);
        this.K = new smc(this, false);
        this.L = new smc(this, true);
        this.b = str;
        this.s = qpcVar;
    }

    public final void a(SurfaceTexture surfaceTexture, boolean z) {
        if (!z) {
            this.K.a(surfaceTexture);
            e(this.K);
            return;
        }
        this.L.a(surfaceTexture);
        synchronized (this.c) {
            d1 d1Var = this.d;
            if (d1Var != null) {
                d1Var.post(this.L);
            } else {
                fd4.b("can't create background surface. render thread is null");
            }
        }
    }

    public final void b(EglBase.Context context, int[] iArr, qnc qncVar) {
        synchronized (this.c) {
            if (this.d != null) {
                throw new IllegalStateException(this.b + "Already initialized");
            }
            c("Initializing VoIPEglRenderer");
            this.w = qncVar;
            this.a = false;
            HandlerThread handlerThread = new HandlerThread(this.b + "VoIPEglRenderer");
            handlerThread.start();
            byte b = 14;
            d1 d1Var = new d1(handlerThread.getLooper(), new rmc((bqb) this), b);
            this.d = d1Var;
            d1Var.post(new c9c((bqb) this, context, iArr, b));
            this.d.post(this.K);
        }
    }

    public final void c(String str) {
        Logging.d("VoIPEglRenderer", this.b + str);
    }

    public final void d(boolean z) {
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        Matrix matrix = this.x;
        matrix.reset();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preRotate(this.I);
        matrix.preScale(this.H ? -1.0f : 1.0f, 1.0f);
        matrix.preScale(1.0f, -1.0f);
        matrix.preTranslate(-0.5f, -0.5f);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                xjc.d();
            } else {
                if (!z) {
                    throw null;
                }
                it.remove();
                throw null;
            }
        }
    }

    public final void e(Runnable runnable) {
        synchronized (this.c) {
            d1 d1Var = this.d;
            if (d1Var != null) {
                d1Var.post(runnable);
            }
        }
    }

    public final void f(uo3 uo3Var, boolean z) {
        this.K.a(null);
        synchronized (this.c) {
            d1 d1Var = this.d;
            if (d1Var != null) {
                d1Var.removeCallbacks(this.K);
                this.d.postAtFrontOfQueue(new tt6((Object) this, z, (Object) uo3Var, (byte) 28));
            } else if (uo3Var != null) {
                uo3Var.run();
            }
        }
    }

    public void g(float f) {
        long j;
        c("setFpsReduction: " + f);
        synchronized (this.f) {
            long j2 = this.n;
            if (f <= 0.0f) {
                j = Long.MAX_VALUE;
                this.n = Long.MAX_VALUE;
            } else {
                j = (long) (1.0E9f / f);
                this.n = j;
            }
            if (j != j2) {
                this.h = System.nanoTime();
            }
        }
    }

    public final void h(boolean z) {
        c("setMirrorHorizontally: " + z);
        synchronized (this.F) {
            this.H = z;
        }
    }

    public final void i(int i) {
        synchronized (this.F) {
            this.I = i;
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        synchronized (this.c) {
            if (this.d == null) {
                c("Dropping frame - Not initialized or already released.");
                return;
            }
            synchronized (this.y) {
                try {
                    VideoFrame videoFrame2 = this.E;
                    if (videoFrame2 != null) {
                        videoFrame2.release();
                    }
                    this.E = videoFrame;
                    videoFrame.retain();
                    this.d.post(new qmc(this, (byte) 0));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
