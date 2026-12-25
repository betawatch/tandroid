// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class se3 implements r95 {
    public final Context a;
    public final re3 b;
    public oi3 c;
    public final rq2 d;
    public p95 e;
    public q95 f;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public o95 g = new es2((byte) 20);
    public Executor h = gv3.a;

    public se3(Context context, re3 re3Var, rq2 rq2Var) {
        this.a = context;
        this.b = re3Var;
        this.d = rq2Var;
        byte b = 17;
        this.e = new mqf(b);
        this.f = new ntf(b);
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = i1e.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            fle.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            k29 h = k29.h(this.j, this.k);
            int b = r06.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            objArr[0] = h;
            zp9 o = x06.o(1, objArr);
            zp9 zp9Var = zp9.e;
            rq2 rq2Var = this.d;
            this.c = oi3.j(this.a, o, zp9Var, rq2Var, rq2Var.c == 1 ? 2 : 0);
        }
    }

    @Override // r95
    public final void b() {
        this.f.m();
    }

    @Override // r95
    public final void c(l95 l95Var, s95 s95Var, long j) {
        try {
            a(s95Var.c, s95Var.d);
            this.c.getClass();
            throw null;
        } catch (jzc | u95 e) {
            this.h.execute(new gj2((Object) this, (Object) e, j, (byte) 20));
        }
    }

    @Override // r95
    public final void d(s95 s95Var) {
        this.e.Y(s95Var);
        this.e.J();
    }

    @Override // r95
    public final void e(Executor executor, qj3 qj3Var) {
        this.g = qj3Var;
        this.h = executor;
    }

    @Override // r95
    public final void f(ma7 ma7Var) {
        this.f = ma7Var;
    }

    @Override // r95
    public final void flush() {
        oi3 oi3Var = this.c;
        if (oi3Var != null) {
            oi3Var.flush();
        }
        this.e.T0();
        this.e.J();
    }

    @Override // r95
    public final void g(p95 p95Var) {
        this.e = p95Var;
        p95Var.J();
    }

    @Override // r95
    public final void release() {
        oi3 oi3Var = this.c;
        if (oi3Var != null) {
            oi3Var.release();
        }
        try {
            i1e.d();
        } catch (u95 e) {
            throw new jzc(e);
        }
    }
}
