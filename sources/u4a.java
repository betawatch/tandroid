// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Size;
import android.view.Choreographer;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_videomessage;
import org.webrtc.EglBase;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class u4a {
    public long A0;
    public long A1;
    public final t4a B;
    public long B0;
    public long B1;
    public final t3a C;
    public long C0;
    public long C1;
    public HandlerThread D;
    public long D0;
    public volatile boolean D1;
    public Handler E;
    public int E0;
    public int E1;
    public SurfaceTexture F;
    public float F0;
    public final float[] F1;
    public Surface G;
    public y5a G0;
    public final r4a G1;
    public SurfaceTexture H;
    public y5a H0;
    public long H1;
    public Surface I;
    public int I0;
    public volatile long I1;
    public long J0;
    public volatile boolean J1;
    public long K0;
    public final q4a K1;
    public EGLSurface L;
    public long L0;
    public long L1;
    public EGLSurface M;
    public long M0;
    public volatile long M1;
    public int N;
    public boolean N0;
    public volatile float N1;
    public int O;
    public volatile boolean O0;
    public volatile float O1;
    public volatile boolean P;
    public long P0;
    public int P1;
    public int Q;
    public long Q0;
    public volatile int Q1;
    public int R;
    public long R0;
    public volatile int R1;
    public int S;
    public int S0;
    public long S1;
    public int T;
    public int T0;
    public long T1;
    public final int[] U;
    public long U0;
    public long U1;
    public final float[] V;
    public long V0;
    public float V1;
    public final float[] W;
    public volatile boolean W0;
    public float W1;
    public d5a X;
    public volatile int X0;
    public float X1;
    public f5a Y;
    public volatile boolean Y0;
    public volatile long Y1;
    public oh6 Z;
    public volatile q3a Z0;
    public volatile long Z1;
    public volatile j32 a;
    public q6a a0;
    public s3a a1;
    public volatile boolean a2;
    public int b;
    public volatile long b0;
    public boolean b1;
    public volatile int b2;
    public int c;
    public volatile long c0;
    public volatile RuntimeException c1;
    public final float[] c2;
    public int d;
    public long d0;
    public final q4a d1;
    public final float[] d2;
    public int e;
    public long e0;
    public i4a e1;
    public boolean e2;
    public ByteBuffer f;
    public long f0;
    public h4a f1;
    public long f2;
    public boolean g;
    public int g0;
    public u3a g1;
    public long g2;
    public long h0;
    public boolean h1;
    public long h2;
    public boolean i0;
    public final ArrayList i1;
    public long i2;
    public int j;
    public volatile float[] j0;
    public final int[] j1;
    public boolean j2;
    public Size k;
    public float[] k0;
    public final FloatBuffer[] k1;
    public final r4a k2;
    public Size l;
    public volatile boolean l0;
    public final int[] l1;
    public Size m;
    public volatile float m0;
    public long m1;
    public final Surface n;
    public volatile float n0;
    public long n1;
    public final Surface o;
    public volatile float o0;
    public boolean o1;
    public final boolean p;
    public volatile float p0;
    public boolean p1;
    public final short q;
    public volatile float q0;
    public boolean q1;
    public final boolean r;
    public int r0;
    public int r1;
    public final f4a s;
    public long s0;
    public int s1;
    public int t;
    public long t0;
    public boolean t1;
    public int u;
    public long u0;
    public boolean u1;
    public int v;
    public long v0;
    public boolean v1;
    public boolean w;
    public boolean w0;
    public int w1;
    public boolean x;
    public boolean x0;
    public byte x1;
    public boolean y;
    public boolean y0;
    public float y1;
    public volatile long z;
    public byte z0;
    public float z1;
    public long h = Long.MIN_VALUE;
    public long i = -1;
    public volatile long A = Long.MAX_VALUE;
    public EGLDisplay J = EGL14.EGL_NO_DISPLAY;
    public EGLContext K = EGL14.EGL_NO_CONTEXT;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [r4a] */
    /* JADX WARN: Type inference failed for: r3v3, types: [r4a] */
    public u4a(Size size, Surface surface, Surface surface2, boolean z, int i, int i2, boolean z2, boolean z3, f4a f4aVar, t4a t4aVar, t3a t3aVar) {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.L = eGLSurface;
        this.M = eGLSurface;
        final byte b = 1;
        this.U = new int[1];
        this.V = new float[16];
        this.W = new float[16];
        this.p0 = 1.0f;
        this.t0 = -1L;
        this.v0 = -1L;
        this.d1 = new q4a(this, (byte) 1);
        this.i1 = new ArrayList();
        this.j1 = new int[3];
        this.k1 = new FloatBuffer[2];
        this.l1 = new int[2];
        this.F1 = new float[16];
        final byte b2 = 0;
        this.G1 = new Choreographer.FrameCallback(this) { // from class: r4a
            public final /* synthetic */ u4a b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                switch (b2) {
                    case 0:
                        u4a u4aVar = this.b;
                        u4aVar.L1 = j;
                        q4a q4aVar = new q4a(u4aVar, (byte) 4);
                        Handler handler = u4aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new dp6((Object) u4aVar, j, (Object) q4aVar, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                    default:
                        u4a u4aVar2 = this.b;
                        q4a q4aVar2 = new q4a(u4aVar2, (byte) 3);
                        Handler handler2 = u4aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new dp6((Object) u4aVar2, j, (Object) q4aVar2, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                }
            }
        };
        this.K1 = new q4a(this, (byte) 2);
        this.c2 = new float[3];
        this.d2 = new float[3];
        this.k2 = new Choreographer.FrameCallback(this) { // from class: r4a
            public final /* synthetic */ u4a b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                switch (b) {
                    case 0:
                        u4a u4aVar = this.b;
                        u4aVar.L1 = j;
                        q4a q4aVar = new q4a(u4aVar, (byte) 4);
                        Handler handler = u4aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new dp6((Object) u4aVar, j, (Object) q4aVar, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                    default:
                        u4a u4aVar2 = this.b;
                        q4a q4aVar2 = new q4a(u4aVar2, (byte) 3);
                        Handler handler2 = u4aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new dp6((Object) u4aVar2, j, (Object) q4aVar2, (byte) 27), (j / 1000000) + 8);
                            break;
                        }
                        break;
                }
            }
        };
        this.k = size;
        this.l = size;
        this.m = size;
        this.n = surface;
        this.o = surface2;
        this.p = z;
        this.q = i;
        this.t = i2;
        this.u = i2;
        this.v = i2;
        this.w = z2;
        this.x = z2;
        this.y = z2;
        this.r = z3;
        this.s = f4aVar;
        this.Q = i;
        this.R = i;
        this.z = 0L;
        this.Y0 = false;
        this.B = t4aVar;
        this.C = t3aVar;
    }

    public static float D(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        return bxb.B(max, 2.0f, 3.0f, max * max);
    }

    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        qac.i(y50.l(str, ": 0x"), Integer.toHexString(EGL14.eglGetError()));
    }

    public final void A(long j) {
        int i;
        int glGetError;
        if (this.a == null || this.g || this.b <= 0 || this.i >= 0) {
            return;
        }
        long j2 = this.h;
        if (j2 == Long.MIN_VALUE || j - j2 >= 250000000) {
            if (this.d == 0) {
                f4a f4aVar = this.s;
                String glGetString = GLES20.glGetString(7938);
                if (glGetString == null || !glGetString.startsWith("OpenGL ES 3")) {
                    f4aVar.b("keyframes unavailable: " + glGetString);
                } else {
                    int i2 = this.b;
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    int i3 = iArr[0];
                    this.c = i3;
                    GLES20.glBindTexture(3553, i3);
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glTexParameteri(3553, 10240, 9729);
                    GLES20.glTexImage2D(3553, 0, 6408, i2, i2, 0, 6408, 5121, null);
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    int i4 = iArr[0];
                    this.d = i4;
                    GLES20.glBindFramebuffer(36160, i4);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.c, 0);
                    int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
                    GLES20.glBindFramebuffer(36160, 0);
                    if (Build.VERSION.SDK_INT >= 24) {
                        GLES20.glGenBuffers(1, iArr, 0);
                        int i5 = iArr[0];
                        this.e = i5;
                        GLES20.glBindBuffer(35051, i5);
                        GLES20.glBufferData(35051, (i2 * i2) << 2, null, 35041);
                        GLES20.glBindBuffer(35051, 0);
                    } else {
                        this.f = ByteBuffer.allocateDirect((i2 * i2) << 2).order(ByteOrder.nativeOrder());
                    }
                    if (glCheckFramebufferStatus != 36053) {
                        f4aVar.b("keyframes unavailable: framebuffer status=0x" + Integer.toHexString(glCheckFramebufferStatus));
                        w();
                    }
                }
                this.g = true;
                return;
            }
            this.h = j;
            int i6 = this.b;
            boolean glIsEnabled = GLES20.glIsEnabled(3089);
            if (glIsEnabled) {
                GLES20.glDisable(3089);
            }
            GLES20.glBindFramebuffer(36008, 0);
            GLES20.glBindFramebuffer(36009, this.d);
            if (this.h1) {
                o4a.a(0, this.q, this.R, this.j1);
                int i7 = this.R;
                int[] iArr2 = this.j1;
                int i8 = i7 - iArr2[1];
                int i9 = iArr2[2];
                int i10 = i8 - i9;
                int i11 = iArr2[0];
                int i12 = i11 + i9;
                int i13 = i9 + i10;
                i = 36008;
                GLES30.glBlitFramebuffer(i11, i10, i12, i13, 0, i6, i6, 0, TLObject.FLAG_14, 9729);
            } else {
                i = 36008;
                GLES30.glBlitFramebuffer(0, 0, this.Q, this.R, 0, i6, i6, 0, TLObject.FLAG_14, 9729);
            }
            GLES20.glBindFramebuffer(i, this.d);
            int i14 = this.e;
            if (i14 != 0) {
                GLES20.glBindBuffer(35051, i14);
                GLES30.glReadPixels(0, 0, i6, i6, 6408, 5121, 0);
                GLES20.glBindBuffer(35051, 0);
            } else {
                this.f.position(0);
                GLES20.glReadPixels(0, 0, i6, i6, 6408, 5121, this.f);
            }
            GLES20.glBindFramebuffer(36160, 0);
            if (glIsEnabled) {
                GLES20.glEnable(3089);
            }
            if (this.j != 0 || (glGetError = GLES20.glGetError()) == 0) {
                this.i = j / 1000;
                return;
            }
            this.s.b("keyframes unavailable: readback error=0x" + Integer.toHexString(glGetError));
            this.g = true;
        }
    }

    public final void B(int i, int i2) {
        GLES20.glBindTexture(36197, i);
        int i3 = i2 == this.q ? 9728 : 9729;
        GLES20.glTexParameteri(36197, 10241, i3);
        GLES20.glTexParameteri(36197, 10240, i3);
    }

    public final int C() {
        float[] fArr = this.j0;
        if (fArr == null) {
            return 0;
        }
        oh6 oh6Var = this.Z;
        if (oh6Var == null) {
            oh6Var = new oh6();
            this.Z = oh6Var;
        }
        if (fArr != this.k0) {
            oh6Var.a(fArr);
            this.k0 = fArr;
        }
        return ((int[]) this.Z.d)[0];
    }

    public final void E() {
        long j = this.H1;
        if (j == 0) {
            j = System.nanoTime();
        }
        EGLExt.eglPresentationTimeANDROID(this.J, this.M, j);
        if (!this.l0) {
            this.I1 = 0L;
            this.J1 = false;
        } else if (this.I1 == 0) {
            this.I1 = j;
        }
    }

    public final void F() {
        Handler handler = this.E;
        HandlerThread handlerThread = this.D;
        if (handler != null) {
            handler.removeCallbacks(this.d1);
        }
        this.E = null;
        this.D = null;
        this.W0 = false;
        if (handler == null || handlerThread == null) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        handler.post(new ig9((Object) this, (Object) handlerThread, (Object) countDownLatch, (byte) 12));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void G(long j) {
        long j2;
        ArrayList arrayList;
        boolean z;
        long j3;
        this.v0 = j;
        boolean z2 = true;
        try {
            c();
            A(j);
        } catch (RuntimeException e) {
            this.s.b("keyframe capture failed: " + e);
            this.g = true;
            this.i = -1L;
        }
        EGLExt.eglPresentationTimeANDROID(this.J, this.L, j);
        long nanoTime = System.nanoTime();
        if (!EGL14.eglSwapBuffers(this.J, this.L)) {
            bf5.o(Integer.toHexString(EGL14.eglGetError()), "Unable to swap EGL buffers: 0x");
            return;
        }
        long nanoTime2 = System.nanoTime();
        this.R0++;
        h4a h4aVar = this.f1;
        long j4 = 1000;
        if (h4aVar == null || this.i1.isEmpty()) {
            j2 = 1000;
        } else {
            int i = 0;
            while (true) {
                int size = this.i1.size();
                arrayList = this.i1;
                if (i >= size) {
                    break;
                }
                TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = (TL_videomessage.TL_videoMessageTrackEvent) arrayList.get(i);
                long j5 = j / j4;
                boolean z3 = tL_videoMessageTrackEvent.instant;
                TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData = tL_videoMessageTrackEvent.data;
                synchronized (h4aVar) {
                    z = z2;
                    j3 = j4;
                    h4aVar.a.add(new g4a(j5, z3, videoMessageTrackEventData));
                }
                i++;
                z2 = z;
                j4 = j3;
            }
            j2 = j4;
            arrayList.clear();
        }
        long j6 = nanoTime2 - nanoTime;
        this.I0++;
        this.J0 += j6;
        this.K0 = Math.max(this.K0, j6);
        if (this.I0 % 30 == 0) {
            this.s.b("encoder swap: average=" + ((this.J0 / this.I0) / 1000000.0f) + " ms, max=" + (this.K0 / 1000000.0f) + " ms");
        }
        t4a t4aVar = this.B;
        if (t4aVar != null) {
            ((e4a) t4aVar).j(j / j2, nanoTime2);
        }
    }

    public final float H() {
        if (this.M1 == 0) {
            return this.q0;
        }
        float max = Math.max(0.0f, Math.min(1.0f, (((this.L1 == 0 || !this.e2) ? (SystemClock.uptimeMillis() - r0) * 1000 : (r4 / 1000) - (r0 * 1000)) / 1000.0f) / 460.0f));
        if (max >= 1.0f) {
            return this.O1;
        }
        return (n6a.d(max, 0.3f, 0.0f, 0.2f) * (this.O1 - this.N1)) + this.N1;
    }

    public final void I() {
        if (this.W0 && t() && this.E1 != 0) {
            try {
                long nanoTime = System.nanoTime();
                x(this.E1, this.F1);
                long nanoTime2 = System.nanoTime() - nanoTime;
                this.P1++;
                this.T1 += nanoTime2;
                this.U1 = Math.max(this.U1, nanoTime2);
                try {
                    Choreographer.getInstance().postFrameCallback(this.G1);
                    return;
                } catch (RuntimeException unused) {
                    Handler handler = this.E;
                    if (handler != null) {
                        handler.postDelayed(this.K1, 8L);
                        return;
                    } else {
                        this.D1 = false;
                        return;
                    }
                }
            } catch (RuntimeException e) {
                this.D1 = false;
                z(e);
                return;
            }
        }
        if (this.P1 > 0) {
            this.s.b("swap ticks=" + this.P1 + ", shown=" + this.Q1 + ", distinct=" + this.R1 + ", renderAvgMs=" + ((this.T1 / this.P1) / 1000000.0f) + ", renderMaxMs=" + (this.U1 / 1000000.0f));
        }
        this.Q1 = 0;
        this.R1 = 0;
        this.P1 = 0;
        this.U1 = 0L;
        this.T1 = 0L;
        if (this.M1 != 0 && SystemClock.uptimeMillis() - this.M1 > 460) {
            this.M1 = 0L;
        }
        this.D1 = false;
    }

    public final TL_videomessage.TL_videoMessageTrackEventDataTrackMap J() {
        TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap = new TL_videomessage.TL_videoMessageTrackEventDataTrackMap();
        boolean z = this.q1;
        short s = this.q;
        int[] iArr = this.j1;
        if (z) {
            o4a.a(this.s1 == this.r1 ? 0 : 1, s, this.R, iArr);
            tL_videoMessageTrackEventDataTrackMap.primary = o4a.b(iArr[0], iArr[1], iArr[2]);
            o4a.a(this.s1 == this.r1 ? 1 : 0, s, this.R, iArr);
            tL_videoMessageTrackEventDataTrackMap.secondary = o4a.b(iArr[0], iArr[1], iArr[2]);
            return tL_videoMessageTrackEventDataTrackMap;
        }
        if (!this.h1) {
            tL_videoMessageTrackEventDataTrackMap.primary = o4a.b(0, 0, this.Q);
            return tL_videoMessageTrackEventDataTrackMap;
        }
        o4a.a(0, s, this.R, iArr);
        tL_videoMessageTrackEventDataTrackMap.primary = o4a.b(iArr[0], iArr[1], iArr[2]);
        return tL_videoMessageTrackEventDataTrackMap;
    }

    public final void K() {
        if (!this.q1 || this.f1 == null) {
            return;
        }
        this.q1 = false;
        this.B1 = 0L;
        l(true, J());
        if (this.t1 || this.u1) {
            this.t1 = false;
            this.u1 = false;
            l(true, new TL_videomessage.TL_videoMessageTrackEventDataLayout());
        }
        u3a u3aVar = this.g1;
        if (u3aVar != null) {
            u3aVar.run();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x007e, code lost:
    
        if (r20 < r10) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(long j) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        u3a u3aVar;
        i4a i4aVar = this.e1;
        if (i4aVar == null || this.f1 == null) {
            return;
        }
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z5 = this.P;
        int i3 = i4aVar.b;
        boolean z6 = true;
        boolean z7 = (i3 & 1) != 0;
        boolean z8 = (i3 & 2) != 0;
        Object[] objArr = this.h1 && this.p && this.O != 0 && elapsedRealtimeNanos - this.m1 < 500000000 && elapsedRealtimeNanos - this.n1 < 500000000;
        Object[] objArr2 = z7 && objArr == true;
        boolean z9 = this.o1;
        boolean z10 = !z9;
        this.o1 = true;
        if (!z9) {
            this.p1 = z7;
        }
        if (objArr2 == true) {
            this.B1 = 0L;
            z2 = this.q1;
            if (!z2) {
                this.q1 = true;
                this.r1 = z5 ? 1 : 0;
                this.s1 = z8 ? 1 - (z5 ? 1 : 0) : z5 ? 1 : 0;
                z2 = true;
            }
            z6 = z10;
        } else {
            boolean z11 = this.q1;
            if (z11) {
                if (objArr != false) {
                    z = z11;
                    long j2 = this.B1;
                    if (j2 == 0) {
                        this.B1 = 560000000 + j;
                    }
                }
                this.q1 = false;
                this.B1 = 0L;
                z2 = false;
                z6 = true;
            } else {
                z = z11;
            }
            z2 = z;
            z6 = z10;
        }
        if (z2) {
            if (z8 ^ (z5 != this.r1)) {
                z3 = true;
                i = this.r1;
                if (z3) {
                    i = 1 - i;
                }
                if (z2 && this.s1 != i && j >= this.C1) {
                    this.s1 = i;
                    z6 = true;
                }
                if (z6) {
                    l(true, J());
                    if (z9 && (u3aVar = this.g1) != null) {
                        u3aVar.run();
                    }
                }
                z4 = !this.q1 && objArr2 == true;
                if (z9 || z4 != this.t1 || z3 != this.u1) {
                    if (z3 != this.u1) {
                        this.C1 = 460000000 + j;
                    }
                    this.t1 = z4;
                    this.u1 = z3;
                    TL_videomessage.TL_videoMessageTrackEventDataLayout tL_videoMessageTrackEventDataLayout = new TL_videomessage.TL_videoMessageTrackEventDataLayout();
                    tL_videoMessageTrackEventDataLayout.swapped = z3;
                    tL_videoMessageTrackEventDataLayout.pip = z4;
                    l(z9 || !objArr == true || this.p1, tL_videoMessageTrackEventDataLayout);
                }
                if (z7 || this.q1) {
                    this.p1 = false;
                }
                i2 = i4aVar.a;
                if (z9 || i2 != this.w1) {
                    this.w1 = i2;
                    TL_videomessage.TL_videoMessageTrackEventDataShape tL_videoMessageTrackEventDataShape = new TL_videomessage.TL_videoMessageTrackEventDataShape();
                    tL_videoMessageTrackEventDataShape.shape = i2 == 1 ? i2 != 2 ? i2 != 3 ? new TL_videomessage.TL_videoMessageShapeCircle() : new TL_videomessage.TL_videoMessageShapeSquircle() : new TL_videomessage.TL_videoMessageShapeHexagon() : new TL_videomessage.TL_videoMessageShapeHeart();
                    l(z10, tL_videoMessageTrackEventDataShape);
                }
                if (i4aVar.d || !this.q1) {
                    if (!z9 && this.v1 && i4aVar.c == this.x1) {
                        return;
                    }
                    this.v1 = true;
                    this.x1 = i4aVar.c;
                    this.z1 = -1.0f;
                    this.y1 = -1.0f;
                    TL_videomessage.TL_videoMessageTrackEventDataPipCorner tL_videoMessageTrackEventDataPipCorner = new TL_videomessage.TL_videoMessageTrackEventDataPipCorner();
                    byte b = this.x1;
                    tL_videoMessageTrackEventDataPipCorner.left = b != 2 || b == 3;
                    tL_videoMessageTrackEventDataPipCorner.bottom = b != 1 || b == 2;
                    l(z10, tL_videoMessageTrackEventDataPipCorner);
                }
                float f = i4aVar.e;
                float f2 = i4aVar.f;
                if (j - this.A1 >= 100000000) {
                    if (Math.abs(f2 - this.z1) + Math.abs(f - this.y1) > 0.01f) {
                        this.A1 = j;
                        this.y1 = f;
                        this.z1 = f2;
                        this.v1 = false;
                        o4a.a(this.s1 == i ? 0 : 1, this.q, this.R, this.j1);
                        TL_videomessage.TL_videoMessageTrackEventDataPipMove tL_videoMessageTrackEventDataPipMove = new TL_videomessage.TL_videoMessageTrackEventDataPipMove();
                        tL_videoMessageTrackEventDataPipMove.x = Math.round(f * this.j1[2] * 10.0f);
                        tL_videoMessageTrackEventDataPipMove.y = Math.round(f2 * this.j1[2] * 10.0f);
                        l(false, tL_videoMessageTrackEventDataPipMove);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z3 = false;
        i = this.r1;
        if (z3) {
        }
        if (z2) {
            this.s1 = i;
            z6 = true;
        }
        if (z6) {
        }
        if (this.q1) {
        }
        if (z9) {
        }
        if (z3 != this.u1) {
        }
        this.t1 = z4;
        this.u1 = z3;
        TL_videomessage.TL_videoMessageTrackEventDataLayout tL_videoMessageTrackEventDataLayout2 = new TL_videomessage.TL_videoMessageTrackEventDataLayout();
        tL_videoMessageTrackEventDataLayout2.swapped = z3;
        tL_videoMessageTrackEventDataLayout2.pip = z4;
        l(z9 || !objArr == true || this.p1, tL_videoMessageTrackEventDataLayout2);
        if (z7) {
        }
        this.p1 = false;
        i2 = i4aVar.a;
        if (z9) {
        }
        this.w1 = i2;
        TL_videomessage.TL_videoMessageTrackEventDataShape tL_videoMessageTrackEventDataShape2 = new TL_videomessage.TL_videoMessageTrackEventDataShape();
        tL_videoMessageTrackEventDataShape2.shape = i2 == 1 ? i2 != 2 ? i2 != 3 ? new TL_videomessage.TL_videoMessageShapeCircle() : new TL_videomessage.TL_videoMessageShapeSquircle() : new TL_videomessage.TL_videoMessageShapeHexagon() : new TL_videomessage.TL_videoMessageShapeHeart();
        l(z10, tL_videoMessageTrackEventDataShape2);
        if (i4aVar.d) {
        }
        if (!z9) {
        }
        this.v1 = true;
        this.x1 = i4aVar.c;
        this.z1 = -1.0f;
        this.y1 = -1.0f;
        TL_videomessage.TL_videoMessageTrackEventDataPipCorner tL_videoMessageTrackEventDataPipCorner2 = new TL_videomessage.TL_videoMessageTrackEventDataPipCorner();
        byte b2 = this.x1;
        tL_videoMessageTrackEventDataPipCorner2.left = b2 != 2 || b2 == 3;
        tL_videoMessageTrackEventDataPipCorner2.bottom = b2 != 1 || b2 == 2;
        l(z10, tL_videoMessageTrackEventDataPipCorner2);
    }

    public final void M(Size size, int i, boolean z) {
        Handler handler = this.E;
        if (!this.W0 || handler == null) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
        handler.post(new s4a(this, size, i, z, runtimeExceptionArr, countDownLatch, (byte) 1));
        try {
            countDownLatch.await();
            RuntimeException runtimeException = runtimeExceptionArr[0];
            if (runtimeException != null) {
                throw runtimeException;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            fv3.f("Input size update was interrupted", e);
        }
    }

    public final void N() {
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.L;
        int[] iArr = this.U;
        if (EGL14.eglQuerySurface(eGLDisplay, eGLSurface, 12375, iArr, 0)) {
            int i = iArr[0];
            if (EGL14.eglQuerySurface(this.J, this.L, 12374, iArr, 0)) {
                int i2 = iArr[0];
                if (i > 0 && i2 > 0 && (i != this.Q || i2 != this.R)) {
                    this.Q = i;
                    this.R = i2;
                    this.s.b("EGL output size changed: " + i + "x" + i2);
                }
                EGLSurface eGLSurface2 = this.M;
                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                    this.S = u(eGLSurface2, 12375);
                    this.T = u(this.M, 12374);
                }
            }
        }
    }

    public final void b() {
        if (this.h1) {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
    }

    public final void c() {
        ByteBuffer byteBuffer;
        long j = this.i;
        if (j >= 0) {
            this.i = -1L;
            int i = this.b;
            int i2 = this.e;
            boolean z = i2 != 0;
            try {
                try {
                    if (z) {
                        GLES20.glBindBuffer(35051, i2);
                        byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, (i * i) << 2, 1);
                    } else {
                        byteBuffer = this.f;
                        byteBuffer.position(0);
                    }
                    j32 j32Var = this.a;
                    if (byteBuffer != null && j32Var != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                        createBitmap.copyPixelsFromBuffer(byteBuffer);
                        createBitmap.setHasAlpha(false);
                        this.j++;
                        j32Var.l(j, createBitmap);
                    }
                    if (z && byteBuffer != null) {
                        GLES30.glUnmapBuffer(35051);
                    }
                    if (z) {
                        GLES20.glBindBuffer(35051, 0);
                    }
                } catch (RuntimeException e) {
                    this.s.b("keyframe readback failed: " + e);
                    this.g = true;
                    if (z) {
                        GLES20.glBindBuffer(35051, 0);
                    }
                }
            } catch (Throwable th) {
                if (z) {
                    GLES20.glBindBuffer(35051, 0);
                }
                throw th;
            }
        }
    }

    public final void d(int i, float[] fArr, int i2, int i3, boolean z) {
        int i4;
        float[] fArr2;
        Size size;
        int i5;
        float f;
        float f2;
        if (this.l0 && this.p && this.O != 0) {
            boolean z2 = this.P;
            if ((z2 ? this.M0 : this.P0) != 0) {
                if (this.Y == null) {
                    this.Y = new f5a();
                }
                if (z2) {
                    i4 = this.N;
                    fArr2 = this.V;
                    size = this.l;
                    i5 = this.u;
                } else {
                    i4 = this.O;
                    fArr2 = this.W;
                    size = this.m;
                    i5 = this.v;
                }
                int i6 = i4;
                float[] fArr3 = fArr2;
                Size size2 = size;
                int i7 = i5;
                Size size3 = this.k;
                int i8 = this.t;
                if (size2 == null || size3 == null) {
                    return;
                }
                float max = Math.max(0.0f, Math.min(1.0f, H()));
                float f3 = this.p0;
                if (max <= 0.001f || max >= 0.999f) {
                    if (max < 0.999f) {
                        if (z) {
                            this.Y.c(i6, fArr3, size2, i7, this.X0, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                            return;
                        }
                        return;
                    } else {
                        f5a f5aVar = this.Y;
                        int i9 = this.X0;
                        if (z) {
                            f5aVar.c(i, fArr, size3, i8, i9, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                            return;
                        } else {
                            f5aVar.c(i6, fArr3, size2, i7, i9, 0.5f, 0.5f, 1.5f, 1.0f, false, i2, i3, 0, 0.0f);
                            return;
                        }
                    }
                }
                if (z) {
                    return;
                }
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glViewport(0, 0, i2, i3);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                int C = C();
                glf.e(max, this.m0, this.n0, this.o0, this.c2, this.d2);
                float f4 = glf.f(max);
                if (f4 > 0.0f) {
                    f5a f5aVar2 = this.Y;
                    int i10 = this.X0;
                    float[] fArr4 = this.c2;
                    f2 = 0.0f;
                    f5aVar2.c(i6, fArr3, size2, i7, i10, fArr4[0], fArr4[1], fArr4[2], f3, true, i2, i3, C, max);
                    f = f3;
                } else {
                    f = f3;
                    f2 = 0.0f;
                }
                f5a f5aVar3 = this.Y;
                int i11 = this.X0;
                float[] fArr5 = this.d2;
                f5aVar3.c(i, fArr, size3, i8, i11, fArr5[0], fArr5[1], fArr5[2], 1.0f, true, i2, i3, C, 1.0f - max);
                if (f4 < 1.0f) {
                    f5a f5aVar4 = this.Y;
                    int i12 = this.X0;
                    float[] fArr6 = this.c2;
                    f5aVar4.c(i6, fArr3, size2, i7, i12, fArr6[0], fArr6[1], fArr6[2], (1.0f - f4) * f, f4 <= f2, i2, i3, C, max);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0113, code lost:
    
        if ((r0 % 60) == 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        long j;
        long j2;
        long j3;
        SurfaceTexture surfaceTexture = z ? this.H : this.F;
        if (!this.W0 || surfaceTexture == null) {
            return;
        }
        try {
            float[] fArr = z ? this.W : this.V;
            int i = z ? this.O : this.N;
            surfaceTexture.updateTexImage();
            surfaceTexture.getTransformMatrix(fArr);
            long timestamp = surfaceTexture.getTimestamp();
            this.L0++;
            if (z) {
                j2 = this.P0 + 1;
                this.P0 = j2;
                j = 1;
                this.n1 = SystemClock.elapsedRealtimeNanos();
            } else {
                j = 1;
                j2 = this.M0 + 1;
                this.M0 = j2;
                this.m1 = SystemClock.elapsedRealtimeNanos();
            }
            if (j2 == j) {
                this.s.b("first GL input frame: input=" + (z ? 1 : 0) + ", cameraTimestampNs=" + timestamp + ", elapsedMs=" + ((System.nanoTime() - this.V0) / 1000000));
            }
            if (z == this.P) {
                if (!this.Y0) {
                    q3a q3aVar = this.Z0;
                    if (!this.b1 && q3aVar != null && !q(i, fArr)) {
                        this.b1 = true;
                        q3aVar.run();
                    }
                    y(i, fArr);
                    return;
                }
                if (this.w && timestamp < this.z) {
                    y(i, fArr);
                    long j4 = this.Q0 + j;
                    this.Q0 = j4;
                    if (j4 == j) {
                        this.s.b("dropping pre-origin camera frame: deltaUs=" + ((timestamp - this.z) / 1000));
                        return;
                    }
                    return;
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long j5 = this.s0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j3 = 50000000;
                    this.U0 = Math.max(this.U0, j6);
                    if (j6 > 50000000) {
                        this.T0++;
                    }
                } else {
                    j3 = 50000000;
                }
                long j7 = this.s0;
                if (j7 != 0 && elapsedRealtimeNanos - j7 <= j3) {
                    int i2 = this.r0;
                    this.r0 = i2 + 1;
                }
                N();
                this.s0 = elapsedRealtimeNanos;
                if (this.d0 != 0) {
                    f(i, timestamp, fArr);
                    return;
                }
                if (this.z0 == 0) {
                    this.w0 = true;
                    long m = m(timestamp);
                    L(m);
                    if (this.q1) {
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, this.Q, this.R);
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                        GLES20.glClear(TLObject.FLAG_14);
                        i(this.s1, 0);
                        i(1 - this.s1, 1);
                    } else {
                        b();
                        d5a d5aVar = this.X;
                        boolean z2 = this.h1;
                        d5aVar.p(i, fArr, elapsedRealtimeNanos, z2 ? this.q : this.Q, z2 ? this.q : this.R);
                    }
                    if (m < this.A) {
                        G(m);
                    }
                    y(i, fArr);
                    return;
                }
                y(i, fArr);
                if (this.y0) {
                    if (!this.x0) {
                        long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                        if (this.X.o(i, fArr) <= 8) {
                            long j8 = this.h0;
                            if (j8 == 0) {
                                this.h0 = elapsedRealtimeNanos2;
                                j8 = elapsedRealtimeNanos2;
                            }
                            if (elapsedRealtimeNanos2 - j8 < 600000000) {
                                return;
                            }
                        }
                        if (this.h0 != 0) {
                            this.s.b("switch black frames skipped: ms=" + ((elapsedRealtimeNanos2 - this.h0) / 1000000.0f));
                        }
                        this.h0 = 0L;
                    }
                    boolean z3 = this.x0;
                    this.X.g(fArr, i, true);
                    this.x0 = true;
                    if (!z3) {
                        long elapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
                        float f = (elapsedRealtimeNanos3 - this.B0) / 1000000.0f;
                        int d = l6a.d(this.G0, this.H0, Math.round(f));
                        this.s.b("camera switch first new frame: waitMs=" + f + ", rollingAverageMs=" + d);
                        this.z0 = (byte) 3;
                        this.A0 = elapsedRealtimeNanos3;
                    }
                    byte b = this.z0;
                    if ((b == 3 || b == 4) && !this.N0) {
                        Handler handler = this.E;
                        if (handler != null) {
                            handler.removeCallbacks(this.d1);
                        }
                        j();
                    }
                }
            }
        } catch (RuntimeException e) {
            z(e);
        }
    }

    public final void f(int i, long j, float[] fArr) {
        Size size;
        int i2;
        int i3;
        float[] fArr2;
        K();
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        float min = Math.min(1.0f, (elapsedRealtimeNanos - this.d0) / 4.6E8f);
        if (this.a0 == null) {
            this.a0 = new q6a();
        }
        boolean z = this.i0;
        if (z) {
            size = this.m;
            i2 = this.v;
        } else {
            size = this.l;
            i2 = this.u;
        }
        boolean z2 = size != null && size.equals(this.k) && i2 == this.t;
        if (!z2 && size != null) {
            this.X.D(size, i2);
        }
        d5a d5aVar = this.X;
        if (z) {
            i3 = this.O;
            fArr2 = this.W;
        } else {
            i3 = this.N;
            fArr2 = this.V;
        }
        d5aVar.f(fArr2, i3, false);
        if (!z2 && size != null) {
            this.X.D(this.k, this.t);
        }
        this.X.f(fArr, i, true);
        b();
        d5a d5aVar2 = this.X;
        q6a q6aVar = this.a0;
        boolean z3 = this.h1;
        d5aVar2.w(q6aVar, min, 0.0f, 1.0f, 0, z3 ? this.q : this.Q, z3 ? this.q : this.R, true);
        long m = m(j);
        if (m < this.A) {
            G(m);
        }
        if (!this.j2) {
            g();
            s();
        }
        s3a s3aVar = this.a1;
        if (s3aVar != null) {
            this.a1 = null;
            s3aVar.run();
        }
        if (min >= 1.0f) {
            this.d0 = 0L;
            this.b2 = 0;
            this.b0 = 150000000 + elapsedRealtimeNanos;
            this.c0 = elapsedRealtimeNanos + 400000000;
        }
    }

    public final void g() {
        if (this.a0 == null || this.M == EGL14.EGL_NO_SURFACE) {
            return;
        }
        float min = Math.min(1.0f, (SystemClock.elapsedRealtimeNanos() - this.d0) / 4.6E8f);
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.M;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            this.X.w(this.a0, min, 0.0f, 1.0f, C(), this.S, this.T, false);
            E();
            EGL14.eglSwapBuffers(this.J, this.M);
            this.b2++;
            r();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, float[] fArr) {
        long j;
        boolean z;
        float[] fArr2;
        long j2;
        long j3;
        float f;
        d5a d5aVar = this.X;
        int i2 = this.S;
        int i3 = this.T;
        d5aVar.getClass();
        GLES20.glDisable(3042);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        d5aVar.b(d5aVar.j, fArr);
        d5a.c(i);
        GLES20.glDrawArrays(5, 0, 4);
        this.e2 = true;
        d(i, fArr, this.S, this.T, false);
        int i4 = this.S;
        int i5 = this.T;
        if (this.l0 && this.p && this.O != 0) {
            float H = H();
            if (H > 0.001f && H < 0.999f) {
                j = 0;
                j2 = j;
                d(i, fArr, this.S, this.T, true);
                this.e2 = false;
                j3 = this.e0;
                if (j3 <= j2 || (j3 < j2 && this.b1)) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    if (this.e0 < j2) {
                        this.e0 = elapsedRealtimeNanos;
                        this.s.b("preview reveal started");
                    }
                    f = (elapsedRealtimeNanos - this.e0) / 4.2E8f;
                    if (f >= 1.0f) {
                        this.e0 = j2;
                    } else {
                        float D = D(f);
                        d5a d5aVar2 = this.X;
                        float f2 = 1.0f - D;
                        float f3 = 36.0f * f2;
                        float max = Math.max(0.0f, Math.min(1.0f, f2 * 3.0f));
                        int i6 = this.S;
                        int i7 = this.T;
                        d5aVar2.getClass();
                        GLES20.glDisable(3042);
                        int i8 = d5aVar2.b;
                        d5aVar2.s(i, fArr, 4, i8, i8);
                        d5aVar2.G = -1.0f;
                        d5aVar2.r(Math.max(0.5f, f3));
                        d5aVar2.G = -1.0f;
                        if (d5aVar2.H == null) {
                            lf0 lf0Var = new lf0("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n", "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uAlpha;\nvoid main() {\n    gl_FragColor = vec4(texture2D(sTexture, vTextureCoord).rgb * uAlpha, uAlpha);\n}\n");
                            d5aVar2.H = lf0Var;
                            d5aVar2.I = GLES20.glGetUniformLocation(lf0Var.a, "uAlpha");
                        }
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, i6, i7);
                        d5aVar2.d(d5aVar2.H, 0, 0);
                        d5aVar2.e(0, 7);
                        GLES20.glUniform1f(d5aVar2.I, max);
                        GLES20.glEnable(3042);
                        GLES20.glBlendFunc(772, 771);
                        GLES20.glDrawArrays(5, 0, 4);
                        GLES20.glDisable(3042);
                    }
                }
                E();
            }
        }
        if (this.z0 == 0 || !this.N0) {
            j = 0;
            if (this.d0 == 0 && SystemClock.elapsedRealtimeNanos() >= this.c0) {
                z = false;
                if (this.a2 || z) {
                    fArr2 = this.j0;
                    if (fArr2 == null && (this.l0 || z)) {
                        fArr2 = i6a.c[0];
                    }
                    if (fArr2 != null) {
                        oh6 oh6Var = this.Z;
                        if (oh6Var == null) {
                            oh6Var = new oh6();
                            this.Z = oh6Var;
                        }
                        if (fArr2 != this.k0) {
                            oh6Var.a(fArr2);
                            this.k0 = fArr2;
                        }
                        oh6 oh6Var2 = this.Z;
                        oh6Var2.getClass();
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, i4, i5);
                        GLES20.glEnable(3042);
                        GLES20.glBlendFunc(0, 771);
                        GLES20.glUseProgram(oh6Var2.a);
                        GLES20.glEnableVertexAttribArray(0);
                        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) oh6Var2.f);
                        GLES20.glUniform1f(oh6Var2.c, 1.5f / Math.max(1.0f, i4 * 0.5f));
                        GLES20.glActiveTexture(33985);
                        GLES20.glBindTexture(3553, ((int[]) oh6Var2.d)[0]);
                        GLES20.glUniform1i(oh6Var2.b, 1);
                        GLES20.glDrawArrays(5, 0, 4);
                        GLES20.glActiveTexture(33984);
                        GLES20.glDisable(3042);
                    }
                }
                j2 = j;
                d(i, fArr, this.S, this.T, true);
                this.e2 = false;
                j3 = this.e0;
                if (j3 <= j2) {
                }
                long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                if (this.e0 < j2) {
                }
                f = (elapsedRealtimeNanos2 - this.e0) / 4.2E8f;
                if (f >= 1.0f) {
                }
                E();
            }
        } else {
            j = 0;
        }
        z = true;
        if (this.a2) {
        }
        fArr2 = this.j0;
        if (fArr2 == null) {
            fArr2 = i6a.c[0];
        }
        if (fArr2 != null) {
        }
        j2 = j;
        d(i, fArr, this.S, this.T, true);
        this.e2 = false;
        j3 = this.e0;
        if (j3 <= j2) {
        }
        long elapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
        if (this.e0 < j2) {
        }
        f = (elapsedRealtimeNanos22 - this.e0) / 4.2E8f;
        if (f >= 1.0f) {
        }
        E();
    }

    public final void i(int i, int i2) {
        Size size;
        int i3;
        float[] fArr;
        if (i == 1) {
            size = this.m;
            i3 = this.v;
            fArr = this.W;
        } else {
            size = this.l;
            i3 = this.u;
            fArr = this.V;
        }
        if (size != null) {
            if ((i == 1 ? this.P0 : this.M0) != 0) {
                boolean B = d5a.B(fArr);
                int height = ((((size.getHeight() + (size.getWidth() * 31)) * 31) + i3) * 31) + (this.X0 << 1) + (B ? 1 : 0);
                FloatBuffer[] floatBufferArr = this.k1;
                if (floatBufferArr[i] == null || this.l1[i] != height) {
                    floatBufferArr[i] = d5a.j(size, i3, B, this.X0);
                    this.l1[i] = height;
                }
                o4a.a(i2, this.q, this.R, this.j1);
                d5a d5aVar = this.X;
                int i4 = i == 1 ? this.O : this.N;
                FloatBuffer floatBuffer = this.k1[i];
                int[] iArr = this.j1;
                int i5 = iArr[0];
                int i6 = this.R - iArr[1];
                int i7 = iArr[2];
                d5aVar.getClass();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glViewport(i5, i6 - i7, i7, i7);
                GLES20.glDisable(3042);
                z4a z4aVar = d5aVar.j;
                GLES20.glUseProgram(z4aVar.a);
                d5aVar.r.position(0);
                GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) d5aVar.r);
                floatBuffer.position(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer);
                GLES20.glUniformMatrix4fv(z4aVar.d, 1, false, fArr, 0);
                d5a.c(i4);
                GLES20.glDrawArrays(5, 0, 4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x023b A[Catch: RuntimeException -> 0x02fa, TryCatch #1 {RuntimeException -> 0x02fa, blocks: (B:98:0x01c0, B:100:0x01d4, B:102:0x01ea, B:105:0x01f1, B:108:0x0230, B:110:0x023b, B:113:0x0244, B:114:0x0249, B:116:0x0264, B:117:0x0267, B:121:0x0274, B:124:0x0290, B:125:0x027c, B:127:0x0280, B:128:0x028d, B:129:0x02b3, B:131:0x02b7, B:133:0x02bb, B:137:0x02c3, B:138:0x02da, B:141:0x02ec, B:144:0x02e0, B:145:0x02c9, B:149:0x0247, B:150:0x023e, B:153:0x01fb, B:156:0x020b, B:158:0x0211, B:159:0x021d), top: B:97:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0244 A[Catch: RuntimeException -> 0x02fa, TryCatch #1 {RuntimeException -> 0x02fa, blocks: (B:98:0x01c0, B:100:0x01d4, B:102:0x01ea, B:105:0x01f1, B:108:0x0230, B:110:0x023b, B:113:0x0244, B:114:0x0249, B:116:0x0264, B:117:0x0267, B:121:0x0274, B:124:0x0290, B:125:0x027c, B:127:0x0280, B:128:0x028d, B:129:0x02b3, B:131:0x02b7, B:133:0x02bb, B:137:0x02c3, B:138:0x02da, B:141:0x02ec, B:144:0x02e0, B:145:0x02c9, B:149:0x0247, B:150:0x023e, B:153:0x01fb, B:156:0x020b, B:158:0x0211, B:159:0x021d), top: B:97:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0264 A[Catch: RuntimeException -> 0x02fa, TryCatch #1 {RuntimeException -> 0x02fa, blocks: (B:98:0x01c0, B:100:0x01d4, B:102:0x01ea, B:105:0x01f1, B:108:0x0230, B:110:0x023b, B:113:0x0244, B:114:0x0249, B:116:0x0264, B:117:0x0267, B:121:0x0274, B:124:0x0290, B:125:0x027c, B:127:0x0280, B:128:0x028d, B:129:0x02b3, B:131:0x02b7, B:133:0x02bb, B:137:0x02c3, B:138:0x02da, B:141:0x02ec, B:144:0x02e0, B:145:0x02c9, B:149:0x0247, B:150:0x023e, B:153:0x01fb, B:156:0x020b, B:158:0x0211, B:159:0x021d), top: B:97:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x027c A[Catch: RuntimeException -> 0x02fa, TryCatch #1 {RuntimeException -> 0x02fa, blocks: (B:98:0x01c0, B:100:0x01d4, B:102:0x01ea, B:105:0x01f1, B:108:0x0230, B:110:0x023b, B:113:0x0244, B:114:0x0249, B:116:0x0264, B:117:0x0267, B:121:0x0274, B:124:0x0290, B:125:0x027c, B:127:0x0280, B:128:0x028d, B:129:0x02b3, B:131:0x02b7, B:133:0x02bb, B:137:0x02c3, B:138:0x02da, B:141:0x02ec, B:144:0x02e0, B:145:0x02c9, B:149:0x0247, B:150:0x023e, B:153:0x01fb, B:156:0x020b, B:158:0x0211, B:159:0x021d), top: B:97:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0247 A[Catch: RuntimeException -> 0x02fa, TryCatch #1 {RuntimeException -> 0x02fa, blocks: (B:98:0x01c0, B:100:0x01d4, B:102:0x01ea, B:105:0x01f1, B:108:0x0230, B:110:0x023b, B:113:0x0244, B:114:0x0249, B:116:0x0264, B:117:0x0267, B:121:0x0274, B:124:0x0290, B:125:0x027c, B:127:0x0280, B:128:0x028d, B:129:0x02b3, B:131:0x02b7, B:133:0x02bb, B:137:0x02c3, B:138:0x02da, B:141:0x02ec, B:144:0x02e0, B:145:0x02c9, B:149:0x0247, B:150:0x023e, B:153:0x01fb, B:156:0x020b, B:158:0x0211, B:159:0x021d), top: B:97:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x023e A[Catch: RuntimeException -> 0x02fa, TryCatch #1 {RuntimeException -> 0x02fa, blocks: (B:98:0x01c0, B:100:0x01d4, B:102:0x01ea, B:105:0x01f1, B:108:0x0230, B:110:0x023b, B:113:0x0244, B:114:0x0249, B:116:0x0264, B:117:0x0267, B:121:0x0274, B:124:0x0290, B:125:0x027c, B:127:0x0280, B:128:0x028d, B:129:0x02b3, B:131:0x02b7, B:133:0x02bb, B:137:0x02c3, B:138:0x02da, B:141:0x02ec, B:144:0x02e0, B:145:0x02c9, B:149:0x0247, B:150:0x023e, B:153:0x01fb, B:156:0x020b, B:158:0x0211, B:159:0x021d), top: B:97:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090 A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016a A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0172 A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0143 A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0165 A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0146 A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013d A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0079 A[Catch: RuntimeException -> 0x01b8, TryCatch #0 {RuntimeException -> 0x01b8, blocks: (B:9:0x001b, B:11:0x002d, B:12:0x0031, B:15:0x003a, B:17:0x003f, B:20:0x0065, B:25:0x008c, B:27:0x0090, B:28:0x0097, B:30:0x009f, B:35:0x00af, B:37:0x00b1, B:41:0x00cd, B:56:0x016a, B:58:0x0172, B:61:0x018f, B:64:0x017a, B:66:0x017e, B:67:0x018c, B:69:0x012d, B:71:0x013a, B:74:0x0143, B:75:0x0148, B:77:0x0165, B:78:0x0146, B:79:0x013d, B:80:0x00ef, B:82:0x00f5, B:84:0x00ff, B:86:0x00bc, B:88:0x0079), top: B:8:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        long j;
        float D;
        float f;
        long n;
        byte b;
        long j2;
        long j3;
        long j4;
        d5a d5aVar;
        byte b2;
        long j5;
        boolean z;
        boolean z2;
        float min;
        long j6;
        float f2;
        boolean z3;
        EGLSurface eGLSurface;
        long n2;
        byte b3;
        if (!this.W0 || this.z0 == 0) {
            return;
        }
        K();
        float f3 = 0.0f;
        if (!this.N0) {
            try {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long j7 = elapsedRealtimeNanos - this.A0;
                byte b4 = this.z0;
                if (b4 == 1) {
                    this.F0 = o(elapsedRealtimeNanos);
                    j = 1000000;
                    if (j7 >= Math.max(33L, this.E0) * 1000000) {
                        this.z0 = this.x0 ? (byte) 3 : (byte) 2;
                        this.A0 = elapsedRealtimeNanos;
                    }
                } else {
                    j = 1000000;
                    if (b4 == 2) {
                        this.F0 = o(elapsedRealtimeNanos);
                    } else if (b4 == 3 || b4 == 4) {
                        long j8 = this.C0;
                        if (j7 < j8) {
                            f = D(j7 / j8);
                            D = 1.0f;
                        } else {
                            this.z0 = (byte) 4;
                            D = 1.0f - D((j7 - j8) / this.D0);
                            f = 1.0f;
                        }
                        b();
                        d5a d5aVar2 = this.X;
                        float f4 = this.F0;
                        boolean z4 = this.h1;
                        d5aVar2.t(f4, D, f, !z4 ? this.q : this.Q, !z4 ? this.q : this.R);
                        this.S0++;
                        n = n();
                        if (n < this.A) {
                            G(n);
                        }
                        long j9 = this.C0 + this.D0;
                        if (this.z0 == 4 && j7 >= j9) {
                            d5aVar = this.X;
                            if (d5aVar.F) {
                                b2 = 0;
                            } else {
                                if (d5aVar.h) {
                                    d5aVar.z = d5aVar.C;
                                    d5aVar.A = d5aVar.B;
                                    d5aVar.E = true;
                                    d5aVar.D = elapsedRealtimeNanos;
                                }
                                b2 = 0;
                                d5aVar.F = false;
                            }
                            this.z0 = b2;
                            this.s.b("synthetic camera switch completed: elapsedMs=" + ((elapsedRealtimeNanos - this.B0) / 1000000.0f) + ", syntheticFrames=" + this.S0);
                        }
                        b = this.z0;
                        if (b != 0 || this.E == null) {
                            return;
                        }
                        if (this.x0 && (b == 3 || b == 4)) {
                            j3 = j9 - j7;
                            j4 = 70;
                            j2 = 33;
                        } else {
                            j2 = 33;
                            long max = Math.max(33L, this.E0);
                            Long.signum(max);
                            j3 = (max * j) - j7;
                            j4 = 33;
                        }
                        this.E.postDelayed(this.d1, Math.min(j4, this.z0 == 2 ? j2 : Math.max(1L, (j3 + 999999) / j)));
                        return;
                    }
                }
                D = 1.0f;
                f = 0.0f;
                b();
                d5a d5aVar22 = this.X;
                float f42 = this.F0;
                boolean z42 = this.h1;
                d5aVar22.t(f42, D, f, !z42 ? this.q : this.Q, !z42 ? this.q : this.R);
                this.S0++;
                n = n();
                if (n < this.A) {
                }
                long j92 = this.C0 + this.D0;
                if (this.z0 == 4) {
                    d5aVar = this.X;
                    if (d5aVar.F) {
                    }
                    this.z0 = b2;
                    this.s.b("synthetic camera switch completed: elapsedMs=" + ((elapsedRealtimeNanos - this.B0) / 1000000.0f) + ", syntheticFrames=" + this.S0);
                }
                b = this.z0;
                if (b != 0) {
                    return;
                } else {
                    return;
                }
            } catch (RuntimeException e) {
                this.z0 = (byte) 0;
                z(e);
                return;
            }
        }
        try {
            long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            this.F0 = o(elapsedRealtimeNanos2);
            long j10 = this.H1;
            if (j10 == 0) {
                j10 = System.nanoTime();
            }
            boolean z5 = this.f2 == 0;
            s();
            if (z5) {
                j5 = 0;
                z = true;
            } else {
                j5 = 0;
                z = true;
                if (j10 - this.i2 < Math.min(50000000L, (long) (this.Z1 * 1.25f)) - 2000000) {
                    z2 = false;
                    boolean z6 = elapsedRealtimeNanos2 - this.h2 < 30000000 ? z : false;
                    min = !z5 ? 0.0f : Math.min(1.0f, Math.max(0.0f, (j10 - this.f2) / 4.6E8f));
                    if (this.a0 == null) {
                        this.a0 = new q6a();
                    }
                    int C = C();
                    if (this.x0 && this.g2 == j5) {
                        this.g2 = min >= 0.5f ? -1L : elapsedRealtimeNanos2;
                    }
                    j6 = this.g2;
                    if (j6 != j5) {
                        if (j6 < j5) {
                            f2 = 1.0f;
                            float D2 = D(Math.min(1.0f, 2.0f * min));
                            z3 = (min >= 1.0f || f2 < 1.0f) ? false : z;
                            if (!z2 || z6 || z3) {
                                if ((!z2 || z3) && (eGLSurface = this.M) != EGL14.EGL_NO_SURFACE && EGL14.eglMakeCurrent(this.J, eGLSurface, eGLSurface, this.K)) {
                                    this.i2 = j10;
                                    this.X.w(this.a0, min, D2, f2, C, this.S, this.T, false);
                                    E();
                                    EGL14.eglSwapBuffers(this.J, this.M);
                                    this.b2++;
                                    r();
                                }
                                if (!z3 || z6) {
                                    this.h2 = elapsedRealtimeNanos2;
                                    b();
                                    d5a d5aVar3 = this.X;
                                    q6a q6aVar = this.a0;
                                    boolean z7 = this.h1;
                                    d5aVar3.w(q6aVar, min, D2, f2, 0, z7 ? this.q : this.Q, z7 ? this.q : this.R, true);
                                    this.S0++;
                                    n2 = n();
                                    if (n2 < this.A) {
                                        G(n2);
                                    }
                                }
                                if (z5) {
                                    this.f2 = System.nanoTime();
                                }
                                if (z3) {
                                    d5a d5aVar4 = this.X;
                                    if (d5aVar4.F) {
                                        if (d5aVar4.h) {
                                            d5aVar4.z = d5aVar4.C;
                                            d5aVar4.A = d5aVar4.B;
                                            d5aVar4.E = z;
                                            d5aVar4.D = elapsedRealtimeNanos2;
                                        }
                                        b3 = 0;
                                        d5aVar4.F = false;
                                    } else {
                                        b3 = 0;
                                    }
                                    this.z0 = b3;
                                    this.b2 = b3;
                                    this.b0 = 150000000 + elapsedRealtimeNanos2;
                                    this.c0 = 400000000 + elapsedRealtimeNanos2;
                                    this.s.b("shape turn completed: elapsedMs=" + ((elapsedRealtimeNanos2 - this.B0) / 1000000.0f));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        f3 = D(Math.min(1.0f, (elapsedRealtimeNanos2 - j6) / 1.6E8f));
                    }
                    f2 = f3;
                    float D22 = D(Math.min(1.0f, 2.0f * min));
                    if (min >= 1.0f) {
                    }
                    if (z2) {
                    }
                    if (!z2) {
                    }
                    this.i2 = j10;
                    this.X.w(this.a0, min, D22, f2, C, this.S, this.T, false);
                    E();
                    EGL14.eglSwapBuffers(this.J, this.M);
                    this.b2++;
                    r();
                    if (!z3) {
                    }
                    this.h2 = elapsedRealtimeNanos2;
                    b();
                    d5a d5aVar32 = this.X;
                    q6a q6aVar2 = this.a0;
                    boolean z72 = this.h1;
                    d5aVar32.w(q6aVar2, min, D22, f2, 0, z72 ? this.q : this.Q, z72 ? this.q : this.R, true);
                    this.S0++;
                    n2 = n();
                    if (n2 < this.A) {
                    }
                    if (z5) {
                    }
                    if (z3) {
                    }
                }
            }
            z2 = z;
            if (elapsedRealtimeNanos2 - this.h2 < 30000000) {
            }
            if (!z5) {
            }
            if (this.a0 == null) {
            }
            int C2 = C();
            if (this.x0) {
                this.g2 = min >= 0.5f ? -1L : elapsedRealtimeNanos2;
            }
            j6 = this.g2;
            if (j6 != j5) {
            }
            f2 = f3;
            float D222 = D(Math.min(1.0f, 2.0f * min));
            if (min >= 1.0f) {
            }
            if (z2) {
            }
            if (!z2) {
            }
            this.i2 = j10;
            this.X.w(this.a0, min, D222, f2, C2, this.S, this.T, false);
            E();
            EGL14.eglSwapBuffers(this.J, this.M);
            this.b2++;
            r();
            if (!z3) {
            }
            this.h2 = elapsedRealtimeNanos2;
            b();
            d5a d5aVar322 = this.X;
            q6a q6aVar22 = this.a0;
            boolean z722 = this.h1;
            d5aVar322.w(q6aVar22, min, D222, f2, 0, z722 ? this.q : this.Q, z722 ? this.q : this.R, true);
            this.S0++;
            n2 = n();
            if (n2 < this.A) {
            }
            if (z5) {
            }
            if (z3) {
            }
        } catch (RuntimeException e2) {
            this.z0 = (byte) 0;
            z(e2);
        }
    }

    public final void k(String str) {
        StringBuilder p = k09.p("preview surface lost: step=", str, ", error=0x");
        p.append(Integer.toHexString(EGL14.eglGetError()));
        this.s.b(p.toString());
        r();
        EGL14.eglDestroySurface(this.J, this.M);
        this.M = EGL14.EGL_NO_SURFACE;
    }

    public final void l(boolean z, TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData) {
        TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = new TL_videomessage.TL_videoMessageTrackEvent();
        tL_videoMessageTrackEvent.instant = z;
        tL_videoMessageTrackEvent.data = videoMessageTrackEventData;
        this.i1.add(tL_videoMessageTrackEvent);
    }

    public final long m(long j) {
        if (this.z != 0) {
            if (this.w) {
                j = Math.max(0L, j - this.z);
            } else {
                if (this.t0 < 0) {
                    this.t0 = j;
                    this.u0 = n();
                }
                j = Math.max(0L, j - this.t0) + this.u0;
            }
        }
        return Math.max(j, this.v0 + 1000);
    }

    public final long n() {
        return Math.max(this.z == 0 ? this.v0 + 33333333 : Math.max(0L, SystemClock.elapsedRealtimeNanos() - this.z), this.v0 + 1000);
    }

    public final float o(long j) {
        long max = Math.max(0L, j - this.B0);
        long max2 = Math.max(33L, this.E0) * 1000000;
        float f = ((this.X.a * 4.0f) / 48.0f) * 1.15f;
        if (max > max2) {
            return f * ((float) Math.sqrt((Math.log1p((max - max2) / max2) * 0.3499999940395355d) + 1.0d));
        }
        float max3 = 1.0f - Math.max(0.0f, Math.min(1.0f, max / max2));
        return (1.0f - (((max3 * max3) * max3) * max3)) * f;
    }

    public final void p() {
        final byte b = 0;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.J = eglGetDisplay;
        if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            qac.g("Unable to get EGL display");
            return;
        }
        int[] iArr = new int[2];
        final byte b2 = 1;
        if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            qac.g("Unable to initialize EGL");
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(this.J, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) || iArr2[0] == 0) {
            qac.g("Unable to choose EGL config");
            return;
        }
        EGLContext eglCreateContext = EGL14.eglCreateContext(this.J, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        this.K = eglCreateContext;
        a("Unable to create EGL context", eglCreateContext != EGL14.EGL_NO_CONTEXT);
        int[] iArr3 = {12344};
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.J, eGLConfigArr[0], this.n, iArr3, 0);
        this.L = eglCreateWindowSurface;
        a("Unable to create EGL surface", eglCreateWindowSurface != EGL14.EGL_NO_SURFACE);
        Surface surface = this.o;
        if (surface != null) {
            EGLSurface eglCreateWindowSurface2 = EGL14.eglCreateWindowSurface(this.J, eGLConfigArr[0], surface, iArr3, 0);
            this.M = eglCreateWindowSurface2;
            a("Unable to create preview EGL surface", eglCreateWindowSurface2 != EGL14.EGL_NO_SURFACE);
            this.S = u(this.M, 12375);
            this.T = u(this.M, 12374);
        }
        r();
        this.s.b("GL initialized: egl=" + iArr[0] + "." + iArr[1] + ", vendor=" + GLES20.glGetString(7936) + ", renderer=" + GLES20.glGetString(7937) + ", version=" + GLES20.glGetString(7938) + ", elapsedMs=" + ((System.nanoTime() - this.V0) / 1000000));
        boolean z = this.p;
        int i = z ? 2 : 1;
        int[] iArr4 = new int[i];
        GLES20.glGenTextures(i, iArr4, 0);
        int i2 = iArr4[0];
        this.N = i2;
        GLES20.glBindTexture(36197, i2);
        B(i2, this.t);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.N);
        this.F = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
        this.F.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) { // from class: p4a
            public final /* synthetic */ u4a b;

            {
                this.b = this;
            }

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                byte b3 = b;
                u4a u4aVar = this.b;
                switch (b3) {
                    case 0:
                        u4aVar.e(false);
                        break;
                    default:
                        u4aVar.e(true);
                        break;
                }
            }
        }, this.E);
        this.G = new Surface(this.F);
        if (z) {
            int i3 = iArr4[1];
            this.O = i3;
            GLES20.glBindTexture(36197, i3);
            B(i3, this.t);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.O);
            this.H = surfaceTexture2;
            surfaceTexture2.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
            this.H.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) { // from class: p4a
                public final /* synthetic */ u4a b;

                {
                    this.b = this;
                }

                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture22) {
                    byte b3 = b2;
                    u4a u4aVar = this.b;
                    switch (b3) {
                        case 0:
                            u4aVar.e(false);
                            break;
                        default:
                            u4aVar.e(true);
                            break;
                    }
                }
            }, this.E);
            this.I = new Surface(this.H);
        }
        d5a d5aVar = new d5a(this.q, Math.min(this.S, this.T), this.k, this.t, this.r);
        this.X = d5aVar;
        int i4 = ((this.X0 % 360) + 360) % 360;
        if (d5aVar.v != i4) {
            d5aVar.v = i4;
            d5aVar.C();
        }
        short s = this.q;
        GLES20.glViewport(0, 0, s, s);
    }

    public final boolean q(int i, float[] fArr) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j = this.f0;
        if (j == 0) {
            this.f0 = elapsedRealtimeNanos;
            j = elapsedRealtimeNanos;
        }
        if (elapsedRealtimeNanos - j > 600000000) {
            return false;
        }
        boolean z = this.X.o(i, fArr) <= 8;
        int i2 = this.g0;
        if (z) {
            this.g0 = i2 + 1;
            return z;
        }
        if (i2 > 0) {
            this.s.b("startup black frames skipped: count=" + this.g0 + ", elapsedMs=" + ((elapsedRealtimeNanos - this.f0) / 1000000.0f));
        }
        return z;
    }

    public final void r() {
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.L;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            return;
        }
        bf5.o(Integer.toHexString(EGL14.eglGetError()), "Unable to make EGL context current: 0x");
    }

    public final void s() {
        if (this.j2) {
            return;
        }
        this.j2 = true;
        try {
            Choreographer.getInstance().postFrameCallback(this.k2);
        } catch (RuntimeException unused) {
            this.j2 = false;
            Handler handler = this.E;
            if (handler != null) {
                handler.postDelayed(this.d1, 16L);
            }
        }
    }

    public final boolean t() {
        if (this.l0 && this.p && this.O != 0) {
            long j = this.M1;
            if (j != 0 && SystemClock.uptimeMillis() - j < 460) {
                return true;
            }
            float H = H();
            if (H > 0.001f && H < 0.999f) {
                return true;
            }
        }
        return this.l0 && this.p && this.O != 0 && SystemClock.uptimeMillis() < this.Y1;
    }

    public final int u(EGLSurface eGLSurface, int i) {
        EGLDisplay eGLDisplay = this.J;
        int[] iArr = this.U;
        return !EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i, iArr, 0) ? this.q : Math.max(1, iArr[0]);
    }

    public final void v() {
        EGLSurface eGLSurface;
        EGLContext eGLContext;
        int i = this.d;
        f4a f4aVar = this.s;
        if (i != 0) {
            try {
                c();
                w();
            } catch (RuntimeException unused) {
            }
            f4aVar.b("keyframes captured: " + this.j);
        }
        q6a q6aVar = this.a0;
        if (q6aVar != null) {
            try {
                GLES20.glDeleteProgram(q6aVar.a);
            } catch (RuntimeException unused2) {
            }
            this.a0 = null;
        }
        f5a f5aVar = this.Y;
        if (f5aVar != null) {
            try {
                GLES20.glDeleteProgram(f5aVar.a);
                GLES20.glDeleteProgram(f5aVar.b);
            } catch (RuntimeException unused3) {
            }
            this.Y = null;
        }
        oh6 oh6Var = this.Z;
        if (oh6Var != null) {
            try {
                GLES20.glDeleteProgram(oh6Var.a);
                GLES20.glDeleteTextures(1, (int[]) oh6Var.d, 0);
            } catch (RuntimeException unused4) {
            }
            this.Z = null;
            this.k0 = null;
        }
        long nanoTime = this.V0 == 0 ? 0L : System.nanoTime() - this.V0;
        StringBuilder sb = new StringBuilder("GL summary: inputFrames=");
        sb.append(this.L0);
        sb.append(", inputFps=");
        sb.append(nanoTime <= 0 ? "n/a" : String.valueOf((this.L0 * 1.0E9d) / nanoTime));
        sb.append(", primaryInputFrames=");
        sb.append(this.M0);
        sb.append(", secondaryInputFrames=");
        sb.append(this.P0);
        sb.append(", preOriginFrames=");
        sb.append(this.Q0);
        sb.append(", submittedFrames=");
        sb.append(this.R0);
        sb.append(", submittedFps=");
        sb.append(nanoTime <= 0 ? "n/a" : String.valueOf((this.R0 * 1.0E9d) / nanoTime));
        sb.append(", syntheticFrames=");
        sb.append(this.S0);
        sb.append(", largeFrameGaps=");
        sb.append(this.T0);
        sb.append(", maxFrameGapMs=");
        sb.append(this.U0 / 1000000.0f);
        sb.append(", gpuSamples=0, gpuAverageMs=n/a, gpuMaxMs=0.0, swapAverageMs=");
        int i2 = this.I0;
        sb.append(i2 != 0 ? Float.valueOf((this.J0 / i2) / 1000000.0f) : "n/a");
        sb.append(", swapMaxMs=");
        sb.append(this.K0 / 1000000.0f);
        f4aVar.b(sb.toString());
        Handler handler = this.E;
        if (handler != null) {
            handler.removeCallbacks(this.d1);
        }
        EGLDisplay eGLDisplay = this.J;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY && (eGLSurface = this.L) != EGL14.EGL_NO_SURFACE && (eGLContext = this.K) != EGL14.EGL_NO_CONTEXT) {
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        }
        SurfaceTexture surfaceTexture = this.F;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        SurfaceTexture surfaceTexture2 = this.H;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setOnFrameAvailableListener(null);
        }
        Surface surface = this.G;
        if (surface != null) {
            surface.release();
            this.G = null;
        }
        SurfaceTexture surfaceTexture3 = this.F;
        if (surfaceTexture3 != null) {
            surfaceTexture3.release();
            this.F = null;
        }
        Surface surface2 = this.I;
        if (surface2 != null) {
            surface2.release();
            this.I = null;
        }
        SurfaceTexture surfaceTexture4 = this.H;
        if (surfaceTexture4 != null) {
            surfaceTexture4.release();
            this.H = null;
        }
        d5a d5aVar = this.X;
        if (d5aVar != null) {
            d5aVar.j.b();
            d5aVar.k.b();
            b5a b5aVar = d5aVar.l;
            if (b5aVar != null) {
                b5aVar.b();
            }
            a5a a5aVar = d5aVar.m;
            if (a5aVar != null) {
                a5aVar.b();
            }
            d5aVar.n.b();
            d5aVar.o.b();
            d5aVar.p.b();
            lf0 lf0Var = d5aVar.H;
            if (lf0Var != null) {
                lf0Var.b();
            }
            lf0 lf0Var2 = d5aVar.q;
            if (lf0Var2 != null) {
                lf0Var2.b();
            }
            int[] iArr = d5aVar.x;
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            int[] iArr2 = d5aVar.w;
            GLES20.glDeleteFramebuffers(iArr2.length, iArr2, 0);
            this.X = null;
        }
        int i3 = this.N;
        if (i3 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
            this.N = 0;
        }
        int i4 = this.O;
        if (i4 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i4}, 0);
            this.O = 0;
        }
        EGLDisplay eGLDisplay2 = this.J;
        if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
            EGLSurface eGLSurface3 = this.L;
            if (eGLSurface3 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.J, eGLSurface3);
            }
            EGLSurface eGLSurface4 = this.M;
            if (eGLSurface4 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.J, eGLSurface4);
            }
            EGLContext eGLContext2 = this.K;
            if (eGLContext2 != EGL14.EGL_NO_CONTEXT) {
                EGL14.eglDestroyContext(this.J, eGLContext2);
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.J);
        }
        this.J = EGL14.EGL_NO_DISPLAY;
        this.K = EGL14.EGL_NO_CONTEXT;
        EGLSurface eGLSurface5 = EGL14.EGL_NO_SURFACE;
        this.L = eGLSurface5;
        this.M = eGLSurface5;
    }

    public final void w() {
        int[] iArr = new int[1];
        int i = this.e;
        if (i != 0) {
            iArr[0] = i;
            GLES20.glDeleteBuffers(1, iArr, 0);
            this.e = 0;
        }
        int i2 = this.d;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.d = 0;
        }
        int i3 = this.c;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.c = 0;
        }
    }

    public final void x(int i, float[] fArr) {
        if (this.M == EGL14.EGL_NO_SURFACE || this.X == null) {
            return;
        }
        if (fArr != this.F1 && this.D1 && t()) {
            this.E1 = i;
            System.arraycopy(fArr, 0, this.F1, 0, 16);
            return;
        }
        float[] fArr2 = this.F1;
        if (fArr != fArr2) {
            this.E1 = i;
            System.arraycopy(fArr, 0, fArr2, 0, 16);
        }
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.M;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            k("make current");
            return;
        }
        try {
            h(i, fArr);
            if (!EGL14.eglSwapBuffers(this.J, this.M)) {
                k("swap");
            }
        } finally {
            r();
        }
    }

    public final void y(int i, float[] fArr) {
        if (this.z0 == 0) {
            x(i, fArr);
        }
        s3a s3aVar = this.a1;
        if (s3aVar != null) {
            this.a1 = null;
            s3aVar.run();
        }
    }

    public final void z(RuntimeException runtimeException) {
        this.s.a("GL error", runtimeException);
        t3a t3aVar = this.C;
        if (t3aVar != null) {
            ap8 ap8Var = t3aVar.b;
            ((f6a) ap8Var.b).i.post(new u5a(ap8Var, runtimeException, (byte) 0));
        }
    }
}
