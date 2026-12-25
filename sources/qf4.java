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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qf4 extends qv2 {
    public static final int[] Q = {2, 3, 6, 7, 8, 9, 11, 14};
    public static final int[] R = {1920, 1088};
    public static final short S;
    public int H;
    public boolean I;
    public n05 J;
    public n05 K;
    public boolean L;
    public ScheduledFuture M;
    public CountDownLatch N;
    public volatile boolean O;
    public volatile RuntimeException P;
    public final l95 d;
    public oi3 e;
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
        S = (int) (swc.S() ? 20000L : 500L);
    }

    public qf4(l95 l95Var, final ozc ozcVar, boolean z, boolean z2) {
        super(ozcVar);
        this.d = l95Var;
        this.L = z;
        this.x = z2;
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            i1e.d();
            int i = iArr[0];
            i1e.b(36197, i, 9729);
            this.f = i;
            SurfaceTexture surfaceTexture = new SurfaceTexture(i);
            this.n = surfaceTexture;
            this.r = new float[16];
            this.s = new ConcurrentLinkedQueue();
            this.w = Executors.newSingleThreadScheduledExecutor(new iw2("ExtTexMgr:Timer", (byte) 2));
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: pf4
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    ozcVar.f(new of4(qf4.this, (byte) 3), false);
                }
            });
            this.h = new Surface(surfaceTexture);
        } catch (u95 e) {
            throw new jzc(e);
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

    @Override // p95
    public final void J() {
        ((ozc) this.a).f(new ih1(this, this.e, (byte) 2), true);
    }

    @Override // qv2, p95
    public final void Y(s95 s95Var) {
        ((ozc) this.a).f(new of4(this, (byte) 4), true);
    }

    @Override // qv2
    public final void d() {
        this.O = true;
    }

    @Override // qv2
    public final void e() {
        this.y = 0;
        this.J = null;
        this.s.clear();
        this.K = null;
        super.e();
    }

    @Override // qv2
    public final Surface f() {
        return this.h;
    }

    @Override // qv2
    public final int g() {
        return this.s.size();
    }

    @Override // qv2
    public final void k(n05 n05Var) {
        this.K = n05Var;
        if (!this.L) {
            this.s.add(n05Var);
        }
        ((ozc) this.a).f(new of4(this, (byte) 0), true);
    }

    @Override // qv2
    public final void l() {
        this.n.release();
        this.h.release();
        this.w.shutdownNow();
    }

    @Override // qv2
    public final void m() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.N = countDownLatch;
        ((ozc) this.a).f(new of4(this, (byte) 2), true);
        try {
            if (!countDownLatch.await(S, TimeUnit.MILLISECONDS)) {
                b2e.g("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            b2e.g("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.N = null;
        if (this.P != null) {
            throw this.P;
        }
    }

    @Override // qv2
    public final void n(n05 n05Var, boolean z) {
        this.L = z;
        if (z) {
            this.K = n05Var;
            gx4 gx4Var = n05Var.a;
            this.n.setDefaultBufferSize(gx4Var.A, gx4Var.B);
        }
    }

    @Override // qv2
    public final void q(oi3 oi3Var) {
        this.y = 0;
        this.e = oi3Var;
    }

    @Override // qv2
    public final void s() {
        ((ozc) this.a).f(new of4(this, (byte) 1), true);
    }

    public final void v() {
        if (this.y == 0 || this.H == 0 || this.J != null) {
            return;
        }
        this.n.updateTexImage();
        this.H--;
        n05 n05Var = (n05) this.s.element();
        this.J = n05Var;
        this.y--;
        this.n.getTransformMatrix(this.r);
        long timestamp = (this.n.getTimestamp() / 1000) + n05Var.b;
        if (this.x) {
            float[] fArr = this.r;
            gx4 gx4Var = n05Var.a;
            int i = gx4Var.A;
            int i2 = gx4Var.B;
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
                LinkedHashMap linkedHashMap = pe3.a;
                synchronized (pe3.class) {
                }
            } else {
                float f = fArr[r11];
                float f2 = fArr[c];
                if (Math.abs(f) + 1.0E-9f < 1.0f) {
                    float copySign = Math.copySign(u(Math.abs(f), i), f);
                    pe3.b();
                    fArr[r11] = copySign;
                    fArr[c] = ((f - copySign) * 0.5f) + f2;
                }
                float f3 = fArr[c3];
                float f4 = fArr[c2];
                if (Math.abs(f3) + 1.0E-9f < 1.0f) {
                    float copySign2 = Math.copySign(u(Math.abs(f3), i2), f3);
                    pe3.b();
                    fArr[c3] = copySign2;
                    fArr[c2] = ((f3 - copySign2) * 0.5f) + f4;
                }
            }
        }
        oi3 oi3Var = this.e;
        oi3Var.getClass();
        oi3Var.h.h("uTexTransformationMatrix", this.r);
        oi3 oi3Var2 = this.e;
        oi3Var2.getClass();
        l95 l95Var = this.d;
        int i6 = this.f;
        gx4 gx4Var2 = n05Var.a;
        oi3Var2.c(l95Var, new s95(i6, -1, gx4Var2.A, gx4Var2.B), timestamp);
        ((n05) this.s.remove()).getClass();
        pe3.c();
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
