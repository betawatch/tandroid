// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sf4 extends sv2 {
    public static final int[] Q = {2, 3, 6, 7, 8, 9, 11, 14};
    public static final int[] R = {1920, 1088};
    public static final short S;
    public int H;
    public boolean I;
    public p05 J;
    public p05 K;
    public boolean L;
    public ScheduledFuture M;
    public CountDownLatch N;
    public volatile boolean O;
    public volatile RuntimeException P;
    public final n95 d;
    public qi3 e;
    public final int f;
    public final Surface h;
    public final SurfaceTexture n;
    public final float[] r;
    public final ConcurrentLinkedQueue s;
    public final ScheduledExecutorService w;
    public final boolean x;
    public int y;

    /* JADX WARN: Type inference failed for: r0v7, types: [int, short] */
    static {
        S = (int) (ayc.S() ? 20000L : 500L);
    }

    public sf4(n95 n95Var, final a1d a1dVar, boolean z, boolean z2) {
        super(a1dVar);
        this.d = n95Var;
        this.L = z;
        this.x = z2;
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            q2e.d();
            int i = iArr[0];
            q2e.b(36197, i, 9729);
            this.f = i;
            SurfaceTexture surfaceTexture = new SurfaceTexture(i);
            this.n = surfaceTexture;
            this.r = new float[16];
            this.s = new ConcurrentLinkedQueue();
            this.w = Executors.newSingleThreadScheduledExecutor(new kw2("ExtTexMgr:Timer", (byte) 2));
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: rf4
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    a1dVar.f(new qf4(sf4.this, (byte) 3), false);
                }
            });
            this.h = new Surface(surfaceTexture);
        } catch (w95 e) {
            throw new v0d(e);
        }
    }

    public static float u(float f, int i) {
        int i2 = i;
        for (int i3 = 2; i3 <= 256; i3 <<= 1) {
            int i4 = (((i + i3) - 1) / i3) * i3;
            if (x(f, i4, i) < x(f, i2, i)) {
                i2 = i4;
            }
        }
        for (int i5 = 0; i5 < 2; i5++) {
            int i6 = R[i5];
            if (i6 >= i && x(f, i6, i) < x(f, i2, i)) {
                i2 = i6;
            }
        }
        return x(f, i2, i) > 1.0E-9f ? f : i / i2;
    }

    public static float x(float f, int i, int i2) {
        float f2 = 1.0f;
        for (int i3 = 0; i3 <= 2; i3++) {
            float f3 = ((i2 - i3) / i) - f;
            if (Math.abs(f3) < f2) {
                f2 = Math.abs(f3);
            }
        }
        return f2;
    }

    @Override // r95
    public final void J() {
        ((a1d) this.a).f(new kh1(this, this.e, (byte) 2), true);
    }

    @Override // sv2, r95
    public final void Z(u95 u95Var) {
        ((a1d) this.a).f(new qf4(this, (byte) 4), true);
    }

    @Override // sv2
    public final void d() {
        this.O = true;
    }

    @Override // sv2
    public final void e() {
        this.y = 0;
        this.J = null;
        this.s.clear();
        this.K = null;
        super.e();
    }

    @Override // sv2
    public final Surface f() {
        return this.h;
    }

    @Override // sv2
    public final int g() {
        return this.s.size();
    }

    @Override // sv2
    public final void k(p05 p05Var) {
        this.K = p05Var;
        if (!this.L) {
            this.s.add(p05Var);
        }
        ((a1d) this.a).f(new qf4(this, (byte) 0), true);
    }

    @Override // sv2
    public final void l() {
        this.n.release();
        this.h.release();
        this.w.shutdownNow();
    }

    @Override // sv2
    public final void m() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.N = countDownLatch;
        ((a1d) this.a).f(new qf4(this, (byte) 2), true);
        try {
            if (!countDownLatch.await(S, TimeUnit.MILLISECONDS)) {
                j3e.g("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            j3e.g("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.N = null;
        if (this.P != null) {
            throw this.P;
        }
    }

    @Override // sv2
    public final void n(p05 p05Var, boolean z) {
        this.L = z;
        if (z) {
            this.K = p05Var;
            ix4 ix4Var = p05Var.a;
            this.n.setDefaultBufferSize(ix4Var.A, ix4Var.B);
        }
    }

    @Override // sv2
    public final void q(qi3 qi3Var) {
        this.y = 0;
        this.e = qi3Var;
    }

    @Override // sv2
    public final void s() {
        ((a1d) this.a).f(new qf4(this, (byte) 1), true);
    }

    public final void v() {
        if (this.y == 0 || this.H == 0 || this.J != null) {
            return;
        }
        this.n.updateTexImage();
        this.H--;
        p05 p05Var = (p05) this.s.element();
        this.J = p05Var;
        this.y--;
        this.n.getTransformMatrix(this.r);
        long timestamp = (this.n.getTimestamp() / 1000) + p05Var.b;
        if (this.x) {
            float[] fArr = this.r;
            ix4 ix4Var = p05Var.a;
            int i = ix4Var.A;
            int i2 = ix4Var.B;
            int i3 = fArr.length != 16 ? 1 : 0;
            int[] iArr = Q;
            for (int i4 = 0; i4 < 8; i4++) {
                i3 |= Math.abs(fArr[iArr[i4]]) > 1.0E-9f ? 1 : 0;
            }
            int i5 = i3 | (Math.abs(fArr[10] - 1.0f) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[15] - 1.0f) > 1.0E-9f ? 1 : 0);
            char c = '\r';
            char c2 = '\f';
            char c3 = 4;
            if (Math.abs(fArr[0]) > 1.0E-9f && Math.abs(fArr[5]) > 1.0E-9f) {
                r2 = (Math.abs(fArr[4]) <= 1.0E-9f ? 0 : 1) | i5 | (Math.abs(fArr[1]) > 1.0E-9f ? 1 : 0);
                c2 = '\r';
                c = '\f';
                c3 = 5;
            } else if (Math.abs(fArr[1]) <= 1.0E-9f || Math.abs(fArr[4]) <= 1.0E-9f) {
                r11 = -1;
                c = 65535;
                c2 = 65535;
                c3 = 65535;
            } else {
                r11 = 1;
                r2 = i5 | (Math.abs(fArr[0]) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[5]) > 1.0E-9f ? 1 : 0);
            }
            if (r2 != 0) {
                LinkedHashMap linkedHashMap = re3.a;
                synchronized (re3.class) {
                }
            } else {
                float f = fArr[r11];
                float f2 = fArr[c];
                if (Math.abs(f) + 1.0E-9f < 1.0f) {
                    float copySign = Math.copySign(u(Math.abs(f), i), f);
                    re3.b();
                    fArr[r11] = copySign;
                    fArr[c] = ((f - copySign) * 0.5f) + f2;
                }
                float f3 = fArr[c3];
                float f4 = fArr[c2];
                if (Math.abs(f3) + 1.0E-9f < 1.0f) {
                    float copySign2 = Math.copySign(u(Math.abs(f3), i2), f3);
                    re3.b();
                    fArr[c3] = copySign2;
                    fArr[c2] = ((f3 - copySign2) * 0.5f) + f4;
                }
            }
        }
        qi3 qi3Var = this.e;
        qi3Var.getClass();
        qi3Var.h.h("uTexTransformationMatrix", this.r);
        qi3 qi3Var2 = this.e;
        qi3Var2.getClass();
        n95 n95Var = this.d;
        int i6 = this.f;
        ix4 ix4Var2 = p05Var.a;
        qi3Var2.c(n95Var, new u95(i6, -1, ix4Var2.A, ix4Var2.B), timestamp);
        ((p05) this.s.remove()).getClass();
        re3.c();
    }

    public final void w() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        while (true) {
            int i = this.H;
            concurrentLinkedQueue = this.s;
            if (i <= 0) {
                break;
            }
            this.H = i - 1;
            this.n.updateTexImage();
            concurrentLinkedQueue.remove();
        }
        if (this.N == null || !concurrentLinkedQueue.isEmpty()) {
            return;
        }
        this.N.countDown();
    }
}
