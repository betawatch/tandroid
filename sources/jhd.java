// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class jhd implements hhd, ghd, xfd {
    public yfd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ob4 a;
    public final nqc b = new nqc(0.0f);
    public final oqc c = new oqc();
    public final oqc d = new oqc();
    public final qo e = new qo(new int[]{xw7.C});
    public final ln4 f;
    public final Runnable h;
    public boolean n;
    public bhd r;
    public byte s;
    public int w;
    public int x;
    public final ihd y;

    public jhd(Runnable runnable) {
        wxc wxcVar = new wxc(this, (byte) 6);
        ln4 ln4Var = new ln4();
        ln4Var.c = s46.a;
        ln4Var.d = new ya5(ln4Var, (byte) 27);
        ln4Var.b = wxcVar;
        ln4Var.a = (long) (bm.x0() * 250.0f * 1.1f);
        this.f = ln4Var;
        this.s = (byte) 1;
        this.y = new ihd(this, (byte) 0);
        this.h = runnable;
        this.a = new ob4(0, new zob(this, runnable, (byte) 8), kb.w, 250L);
    }

    @Override // xfd
    public final void P() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new ihd(this, (byte) 1));
        }
    }

    @Override // xfd
    public final View R() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        qo qoVar = this.e;
        if (!z2 && z) {
            this.n = true;
            qoVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        qoVar.e();
    }

    public final float c() {
        yfd yfdVar = this.E;
        oqc oqcVar = this.d;
        return (yfdVar == null || this.H <= 0) ? oqcVar.d.a : Math.max(this.G, oqcVar.d.a);
    }

    public final float d() {
        yfd yfdVar = this.E;
        oqc oqcVar = this.c;
        return (yfdVar == null || this.H <= 0) ? oqcVar.d.a : Math.max(this.G, oqcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final hx5 f(int i) {
        bhd bhdVar = this.r;
        return bhdVar != null ? bhdVar.a.f(i) : hx5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        bm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + bm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            ihd ihdVar = this.y;
            bm.r(ihdVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                bm.h3(ihdVar, 1000L);
            }
        }
    }

    public final void j(bhd bhdVar) {
        k(bhdVar, this.r != null);
    }

    public final void k(bhd bhdVar, boolean z) {
        hx5 hx5Var;
        hx5 hx5Var2;
        int i;
        ob4 ob4Var;
        bhd b = b(bhdVar);
        this.r = b;
        if (b != null) {
            ygd ygdVar = b.a;
            hx5Var = hx5.a(ygdVar.f(647), ygdVar.g(647));
            hx5Var2 = ygdVar.f(8);
        } else {
            hx5Var = hx5.e;
            hx5Var2 = hx5Var;
        }
        ln4 ln4Var = this.f;
        s46 s46Var = (s46) ln4Var.c;
        boolean z2 = hx5Var2.d > 0;
        s46 s46Var2 = !z ? z2 ? s46.d : s46.a : z2 ? s46.c : s46.b;
        if (s46Var != s46Var2) {
            ln4Var.a(s46Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && hx5Var2.d > 0) {
            this.w = 0;
        }
        hx5 a = hx5.a(hx5Var2, hx5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        hx5 a2 = hx5.a(hx5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ob4 ob4Var2 = this.a;
        oqc oqcVar = this.d;
        oqc oqcVar2 = this.c;
        nqc nqcVar = this.b;
        if (z) {
            if (nqcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ob4Var = ob4Var2;
            } else {
                ob4Var = ob4Var2;
                i = i7;
                if (!oqcVar2.b(i9, i8, i7, i6) && !oqcVar.b(i4, i3, i2, i5)) {
                    if (s46Var != s46Var2) {
                        runnable.run();
                    }
                }
            }
            ob4Var.b();
            nqcVar.c(false);
            oqcVar2.c(false);
            oqcVar.c(false);
            nqcVar.c = i5 > 0 ? 1.0f : 0.0f;
            oqcVar2.e(i9, i8, i, i6);
            oqcVar.e(i4, i3, i2, i5);
            ob4 ob4Var3 = ob4Var;
            ob4Var3.c(0.0f);
            ob4Var3.a(1.0f);
        } else {
            ob4Var2.b();
            nqcVar.d(i5 > 0 ? 1.0f : 0.0f);
            oqcVar2.d(i9, i8, i7, i6);
            oqcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // xfd
    public final void p(bhd bhdVar) {
        bhd b = b(bhdVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // xfd
    public final void w() {
        this.H++;
    }

    public bhd b(bhd bhdVar) {
        return bhdVar;
    }
}
