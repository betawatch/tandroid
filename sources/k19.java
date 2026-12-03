// default package

import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class k19 implements ky9 {
    public final int a;
    public final boolean b;
    public final /* synthetic */ m19 c;

    public k19(m19 m19Var, int i, boolean z) {
        this.c = m19Var;
        this.a = i;
        this.b = z;
    }

    @Override // ky9
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // ky9
    public final void g() {
        int i = this.a;
        m19 m19Var = this.c;
        m19Var.M[i].C();
        o17 o17Var = m19Var.y;
        int v3 = m19Var.d.v3(m19Var.W);
        IOException iOException = (IOException) o17Var.d;
        if (iOException != null) {
            throw iOException;
        }
        ne6 ne6Var = (ne6) o17Var.c;
        if (ne6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = ne6Var.a;
            }
            IOException iOException2 = ne6Var.e;
            if (iOException2 != null && ne6Var.f > v3) {
                throw iOException2;
            }
        }
    }

    @Override // ky9
    public final boolean i() {
        m19 m19Var = this.c;
        return !m19Var.C() && m19Var.M[this.a].A(m19Var.j0);
    }

    @Override // ky9
    public final int m(long j) {
        m19 m19Var = this.c;
        if (m19Var.C()) {
            return 0;
        }
        int i = this.a;
        m19Var.v(i);
        iy9 iy9Var = m19Var.M[i];
        int x = iy9Var.x(j, m19Var.j0);
        iy9Var.L(x);
        if (x == 0) {
            m19Var.x(i);
        }
        return x;
    }

    @Override // ky9
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        m19 m19Var = this.c;
        if (m19Var.C()) {
            return -3;
        }
        int i2 = this.a;
        m19Var.v(i2);
        int F = m19Var.M[i2].F(em4Var, rb3Var, i, m19Var.j0);
        if (F == -3) {
            m19Var.x(i2);
        }
        return F;
    }
}
