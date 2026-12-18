// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qd3 implements k85 {
    public final Context a;
    public final pd3 b;
    public lh3 c;
    public final rp2 d;
    public i85 e;
    public j85 f;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public h85 g = new dr2((byte) 20);
    public Executor h = bu3.a;

    public qd3(Context context, pd3 pd3Var, rp2 rp2Var) {
        this.a = context;
        this.b = pd3Var;
        this.d = rp2Var;
        byte b = 17;
        this.e = new ipf(b);
        this.f = new jsf(b);
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = c0e.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            sje.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            x19 h = x19.h(this.j, this.k);
            int b = oz5.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            objArr[0] = h;
            hp9 o = uz5.o(1, objArr);
            hp9 hp9Var = hp9.e;
            rp2 rp2Var = this.d;
            this.c = lh3.j(this.a, o, hp9Var, rp2Var, rp2Var.c == 1 ? 2 : 0);
        }
    }

    @Override // k85
    public final void b() {
        this.f.h();
    }

    @Override // k85
    public final void c(e85 e85Var, l85 l85Var, long j) {
        try {
            a(l85Var.c, l85Var.d);
            this.c.getClass();
            throw null;
        } catch (kyc | n85 e) {
            this.h.execute(new ei2((Object) this, (Object) e, j, (byte) 20));
        }
    }

    @Override // k85
    public final void d(l85 l85Var) {
        this.e.g0(l85Var);
        this.e.G();
    }

    @Override // k85
    public final void e(Executor executor, ni3 ni3Var) {
        this.g = ni3Var;
        this.h = executor;
    }

    @Override // k85
    public final void f(p97 p97Var) {
        this.f = p97Var;
    }

    @Override // k85
    public final void flush() {
        lh3 lh3Var = this.c;
        if (lh3Var != null) {
            lh3Var.flush();
        }
        this.e.O0();
        this.e.G();
    }

    @Override // k85
    public final void g(i85 i85Var) {
        this.e = i85Var;
        i85Var.G();
    }

    @Override // k85
    public final void release() {
        lh3 lh3Var = this.c;
        if (lh3Var != null) {
            lh3Var.release();
        }
        try {
            c0e.d();
        } catch (n85 e) {
            throw new kyc(e);
        }
    }
}
