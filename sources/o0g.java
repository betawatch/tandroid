// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class o0g implements m0g, l0g, dzf {
    public ezf H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final lc4 a;
    public final o8f b = new o8f(0.0f);
    public final p8f c = new p8f();
    public final p8f d = new p8f();
    public final cp e = new cp(new int[]{yv7.C});
    public final jo4 f;
    public final Runnable h;
    public boolean n;
    public g0g r;
    public byte s;
    public int w;
    public int x;
    public final n0g y;

    public o0g(Runnable runnable) {
        tkf tkfVar = new tkf(this, (byte) 4);
        jo4 jo4Var = new jo4();
        jo4Var.c = o46.a;
        jo4Var.d = new xy5(jo4Var, (byte) 5);
        jo4Var.b = tkfVar;
        jo4Var.a = (long) (nm.x0() * 250.0f * 1.1f);
        this.f = jo4Var;
        this.s = (byte) 1;
        this.y = new n0g(this, (byte) 0);
        this.h = runnable;
        this.a = new lc4(0, new cj9(this, runnable, (byte) 17), ib.w, 250L);
    }

    @Override // dzf
    public final void W() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new n0g(this, (byte) 1));
        }
    }

    @Override // dzf
    public final View Y() {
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
        ezf ezfVar = this.H;
        p8f p8fVar = this.d;
        return (ezfVar == null || this.K <= 0) ? p8fVar.d.a : Math.max(this.J, p8fVar.d.a);
    }

    public final float d() {
        ezf ezfVar = this.H;
        p8f p8fVar = this.c;
        return (ezfVar == null || this.K <= 0) ? p8fVar.d.a : Math.max(this.J, p8fVar.d.a);
    }

    public final int e() {
        return (this.H == null || this.K <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.J, Math.max(f(527).d, this.w));
    }

    public final dx5 f(int i) {
        g0g g0gVar = this.r;
        return g0gVar != null ? g0gVar.a.f(i) : dx5.e;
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
            n0g n0gVar = this.y;
            nm.r(n0gVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                nm.i3(n0gVar, 1000L);
            }
        }
    }

    public final void j(g0g g0gVar) {
        k(g0gVar, this.r != null);
    }

    public final void k(g0g g0gVar, boolean z) {
        dx5 dx5Var;
        dx5 dx5Var2;
        int i;
        lc4 lc4Var;
        g0g b = b(g0gVar);
        this.r = b;
        if (b != null) {
            d0g d0gVar = b.a;
            dx5Var = dx5.a(d0gVar.f(647), d0gVar.g(647));
            dx5Var2 = d0gVar.f(8);
        } else {
            dx5Var = dx5.e;
            dx5Var2 = dx5Var;
        }
        jo4 jo4Var = this.f;
        o46 o46Var = (o46) jo4Var.c;
        boolean z2 = dx5Var2.d > 0;
        o46 o46Var2 = !z ? z2 ? o46.d : o46.a : z2 ? o46.c : o46.b;
        if (o46Var != o46Var2) {
            jo4Var.a(o46Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && dx5Var2.d > 0) {
            this.w = 0;
        }
        dx5 a = dx5.a(dx5Var2, dx5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        dx5 a2 = dx5.a(dx5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        lc4 lc4Var2 = this.a;
        p8f p8fVar = this.d;
        p8f p8fVar2 = this.c;
        o8f o8fVar = this.b;
        if (z) {
            if (o8fVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                lc4Var = lc4Var2;
            } else {
                lc4Var = lc4Var2;
                i = i7;
                if (!p8fVar2.b(i9, i8, i7, i6) && !p8fVar.b(i4, i3, i2, i5)) {
                    if (o46Var != o46Var2) {
                        runnable.run();
                    }
                }
            }
            lc4Var.b();
            o8fVar.c(false);
            p8fVar2.c(false);
            p8fVar.c(false);
            o8fVar.c = i5 > 0 ? 1.0f : 0.0f;
            p8fVar2.e(i9, i8, i, i6);
            p8fVar.e(i4, i3, i2, i5);
            lc4 lc4Var3 = lc4Var;
            lc4Var3.c(0.0f);
            lc4Var3.a(1.0f);
        } else {
            lc4Var2.b();
            o8fVar.d(i5 > 0 ? 1.0f : 0.0f);
            p8fVar2.d(i9, i8, i7, i6);
            p8fVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // dzf
    public final void r(g0g g0gVar) {
        g0g b = b(g0gVar);
        this.J = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // dzf
    public final void z() {
        this.K++;
    }

    public g0g b(g0g g0gVar) {
        return g0gVar;
    }
}
