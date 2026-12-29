// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class j4g implements h4g, g4g, x2g {
    public y2g H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final mc4 a;
    public final fcf b = new fcf(0.0f);
    public final gcf c = new gcf();
    public final gcf d = new gcf();
    public final cp e = new cp(new int[]{ex7.C});
    public final ko4 f;
    public final Runnable h;
    public boolean n;
    public b4g r;
    public byte s;
    public int w;
    public int x;
    public final i4g y;

    public j4g(Runnable runnable) {
        nof nofVar = new nof(this, (byte) 4);
        ko4 ko4Var = new ko4();
        ko4Var.c = p46.a;
        ko4Var.d = new yy5(ko4Var, (byte) 5);
        ko4Var.b = nofVar;
        ko4Var.a = (long) (nm.x0() * 250.0f * 1.1f);
        this.f = ko4Var;
        this.s = (byte) 1;
        this.y = new i4g(this, (byte) 0);
        this.h = runnable;
        this.a = new mc4(0, new uk9(this, runnable, (byte) 17), ib.w, 250L);
    }

    @Override // x2g
    public final void X() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new i4g(this, (byte) 1));
        }
    }

    @Override // x2g
    public final View Z() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        cp cpVar = this.e;
        if (!z2 && z) {
            this.n = true;
            cpVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        cpVar.e();
    }

    public final float c() {
        y2g y2gVar = this.H;
        gcf gcfVar = this.d;
        return (y2gVar == null || this.K <= 0) ? gcfVar.d.a : Math.max(this.J, gcfVar.d.a);
    }

    public final float d() {
        y2g y2gVar = this.H;
        gcf gcfVar = this.c;
        return (y2gVar == null || this.K <= 0) ? gcfVar.d.a : Math.max(this.J, gcfVar.d.a);
    }

    public final int e() {
        return (this.H == null || this.K <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.J, Math.max(f(527).d, this.w));
    }

    public final ex5 f(int i) {
        b4g b4gVar = this.r;
        return b4gVar != null ? b4gVar.a.f(i) : ex5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        nm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + nm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            i4g i4gVar = this.y;
            nm.r(i4gVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                nm.i3(i4gVar, 1000L);
            }
        }
    }

    public final void j(b4g b4gVar) {
        k(b4gVar, this.r != null);
    }

    public final void k(b4g b4gVar, boolean z) {
        ex5 ex5Var;
        ex5 ex5Var2;
        int i;
        mc4 mc4Var;
        b4g b = b(b4gVar);
        this.r = b;
        if (b != null) {
            y3g y3gVar = b.a;
            ex5Var = ex5.a(y3gVar.f(647), y3gVar.g(647));
            ex5Var2 = y3gVar.f(8);
        } else {
            ex5Var = ex5.e;
            ex5Var2 = ex5Var;
        }
        ko4 ko4Var = this.f;
        p46 p46Var = (p46) ko4Var.c;
        boolean z2 = ex5Var2.d > 0;
        p46 p46Var2 = !z ? z2 ? p46.d : p46.a : z2 ? p46.c : p46.b;
        if (p46Var != p46Var2) {
            ko4Var.a(p46Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && ex5Var2.d > 0) {
            this.w = 0;
        }
        ex5 a = ex5.a(ex5Var2, ex5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        ex5 a2 = ex5.a(ex5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        mc4 mc4Var2 = this.a;
        gcf gcfVar = this.d;
        gcf gcfVar2 = this.c;
        fcf fcfVar = this.b;
        if (z) {
            if (fcfVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                mc4Var = mc4Var2;
            } else {
                mc4Var = mc4Var2;
                i = i7;
                if (!gcfVar2.b(i9, i8, i7, i6) && !gcfVar.b(i4, i3, i2, i5)) {
                    if (p46Var != p46Var2) {
                        runnable.run();
                    }
                }
            }
            mc4Var.b();
            fcfVar.c(false);
            gcfVar2.c(false);
            gcfVar.c(false);
            fcfVar.c = i5 > 0 ? 1.0f : 0.0f;
            gcfVar2.e(i9, i8, i, i6);
            gcfVar.e(i4, i3, i2, i5);
            mc4 mc4Var3 = mc4Var;
            mc4Var3.c(0.0f);
            mc4Var3.a(1.0f);
        } else {
            mc4Var2.b();
            fcfVar.d(i5 > 0 ? 1.0f : 0.0f);
            gcfVar2.d(i9, i8, i7, i6);
            gcfVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // x2g
    public final void r(b4g b4gVar) {
        b4g b = b(b4gVar);
        this.J = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // x2g
    public final void z() {
        this.K++;
    }

    public b4g b(b4g b4gVar) {
        return b4gVar;
    }
}
