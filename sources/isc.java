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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class isc implements VideoSink {
    public VideoFrame E;
    public final Object F;
    public float G;
    public boolean H;
    public int I;
    public final GlTextureFrameBuffer J;
    public final hsc K;
    public final hsc L;
    public boolean a;
    public final String b;
    public final Object c;
    public d1 d;
    public final ArrayList e;
    public final Object f;
    public long h;
    public long n;
    public esc r;
    public final evc s;
    public ftc w;
    public final Matrix x;
    public final Object y;

    public isc(String str) {
        evc evcVar = new evc();
        this.c = new Object();
        this.e = new ArrayList();
        this.f = new Object();
        this.x = new Matrix();
        this.y = new Object();
        this.F = new Object();
        this.J = new GlTextureFrameBuffer(6408);
        this.K = new hsc(this, false);
        this.L = new hsc(this, true);
        this.b = str;
        this.s = evcVar;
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
                mf4.b("can't create background surface. render thread is null");
            }
        }
    }

    public final void b(EglBase.Context context, int[] iArr, ftc ftcVar) {
        synchronized (this.c) {
            if (this.d != null) {
                throw new IllegalStateException(this.b + "Already initialized");
            }
            c("Initializing VoIPEglRenderer");
            this.w = ftcVar;
            this.a = false;
            HandlerThread handlerThread = new HandlerThread(this.b + "VoIPEglRenderer");
            handlerThread.start();
            d1 d1Var = new d1(handlerThread.getLooper(), (Object) new gsc((ovb) this), (byte) 14);
            this.d = d1Var;
            d1Var.post(new izb(this, (Object) context, (Object) iArr, (byte) 22));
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
                ffc.d();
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

    public final void f(wp3 wp3Var, boolean z) {
        this.K.a(null);
        synchronized (this.c) {
            d1 d1Var = this.d;
            if (d1Var != null) {
                d1Var.removeCallbacks(this.K);
                this.d.postAtFrontOfQueue(new ymc((Object) this, z, (Object) wp3Var, (byte) 1));
            } else if (wp3Var != null) {
                wp3Var.run();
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
                    this.d.post(new fsc(this, (byte) 0));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
