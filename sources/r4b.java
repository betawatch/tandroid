// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r4b implements lf4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public nf4 f;
    public m4e g;

    public r4b(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            ujd.a();
            return 0;
        }
        m4e m4eVar = this.g;
        m4eVar.getClass();
        int f = m4eVar.f(mf4Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        int i = this.b;
        int i2 = this.a;
        v2h.q((i2 == -1 || i == -1) ? false : true);
        td8 td8Var = new td8(i);
        ((og3) mf4Var).e(td8Var.a, 0, i, false);
        return td8Var.H() == i2;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.f = nf4Var;
        m4e D0 = nf4Var.D0(1024, 4);
        this.g = D0;
        ax4 ax4Var = new ax4();
        String str = this.c;
        ax4Var.r = ht7.n(str);
        ax4Var.s = ht7.n(str);
        uwb.t(ax4Var, D0);
        this.f.S();
        this.f.E0(new t4b());
        this.e = (byte) 1;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
