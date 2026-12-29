// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qb3 implements m55 {
    public final Context a;
    public final pb3 b;
    public nf3 c;
    public final xn2 d;
    public k55 e;
    public l55 f;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public j55 g = new kp2((byte) 20);
    public Executor h = cs3.a;

    public qb3(Context context, pb3 pb3Var, xn2 xn2Var) {
        this.a = context;
        this.b = pb3Var;
        this.d = xn2Var;
        byte b = 17;
        this.e = new jbi(b);
        this.f = new yji(b);
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = agg.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            seh.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            mw8 h = mw8.h(this.j, this.k);
            int b = zu5.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            objArr[0] = h;
            gj9 o = fv5.o(1, objArr);
            gj9 gj9Var = gj9.e;
            xn2 xn2Var = this.d;
            this.c = nf3.j(this.a, o, gj9Var, xn2Var, xn2Var.c == 1 ? 2 : 0);
        }
    }

    @Override // m55
    public final void b() {
        this.f.s();
    }

    @Override // m55
    public final void c(g55 g55Var, n55 n55Var, long j) {
        try {
            a(n55Var.c, n55Var.d);
            this.c.getClass();
            throw null;
        } catch (hef | p55 e) {
            this.h.execute(new og2((Object) this, (Object) e, j, (byte) 20));
        }
    }

    @Override // m55
    public final void d(n55 n55Var) {
        this.e.I(n55Var);
        this.e.C();
    }

    @Override // m55
    public final void e(Executor executor, pg3 pg3Var) {
        this.g = pg3Var;
        this.h = executor;
    }

    @Override // m55
    public final void f(d57 d57Var) {
        this.f = d57Var;
    }

    @Override // m55
    public final void flush() {
        nf3 nf3Var = this.c;
        if (nf3Var != null) {
            nf3Var.flush();
        }
        this.e.F0();
        this.e.C();
    }

    @Override // m55
    public final void g(k55 k55Var) {
        this.e = k55Var;
        k55Var.C();
    }

    @Override // m55
    public final void release() {
        nf3 nf3Var = this.c;
        if (nf3Var != null) {
            nf3Var.release();
        }
        try {
            agg.d();
        } catch (p55 e) {
            throw new hef(e);
        }
    }
}
