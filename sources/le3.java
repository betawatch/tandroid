// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class le3 implements m95 {
    public final Context a;
    public final ke3 b;
    public gi3 c;
    public final kq2 d;
    public k95 e;
    public l95 f;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public j95 g = new xr2((byte) 20);
    public Executor h = bv3.a;

    public le3(Context context, ke3 ke3Var, kq2 kq2Var) {
        this.a = context;
        this.b = ke3Var;
        this.d = kq2Var;
        byte b = 17;
        this.e = new m9h(b);
        this.f = new nch(b);
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = qkf.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            l4g.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            g29 h = g29.h(this.j, this.k);
            int b = l06.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            objArr[0] = h;
            up9 o = r06.o(1, objArr);
            up9 up9Var = up9.e;
            kq2 kq2Var = this.d;
            this.c = gi3.j(this.a, o, up9Var, kq2Var, kq2Var.c == 1 ? 2 : 0);
        }
    }

    @Override // m95
    public final void b() {
        this.f.h();
    }

    @Override // m95
    public final void c(g95 g95Var, n95 n95Var, long j) {
        try {
            a(n95Var.c, n95Var.d);
            this.c.getClass();
            throw null;
        } catch (lie | p95 e) {
            this.h.execute(new yi2((Object) this, (Object) e, j, (byte) 20));
        }
    }

    @Override // m95
    public final void d(n95 n95Var) {
        this.e.M(n95Var);
        this.e.C();
    }

    @Override // m95
    public final void e(Executor executor, ij3 ij3Var) {
        this.g = ij3Var;
        this.h = executor;
    }

    @Override // m95
    public final void f(fa7 fa7Var) {
        this.f = fa7Var;
    }

    @Override // m95
    public final void flush() {
        gi3 gi3Var = this.c;
        if (gi3Var != null) {
            gi3Var.flush();
        }
        this.e.M0();
        this.e.C();
    }

    @Override // m95
    public final void g(k95 k95Var) {
        this.e = k95Var;
        k95Var.C();
    }

    @Override // m95
    public final void release() {
        gi3 gi3Var = this.c;
        if (gi3Var != null) {
            gi3Var.release();
        }
        try {
            qkf.d();
        } catch (p95 e) {
            throw new lie(e);
        }
    }
}
