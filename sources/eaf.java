// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class eaf implements caf, baf, t8f {
    public u8f H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final bg4 a;
    public final bie b = new bie(0.0f);
    public final cie c = new cie();
    public final cie d = new cie();
    public final pp e = new pp(new int[]{e38.C});
    public final fs4 f;
    public final Runnable h;
    public boolean n;
    public w9f r;
    public byte s;
    public int w;
    public int x;
    public final daf y;

    /* JADX WARN: Multi-variable type inference failed */
    public eaf(Runnable runnable) {
        gue gueVar = new gue(this, (byte) 4);
        fs4 fs4Var = new fs4();
        fs4Var.c = la6.a;
        fs4Var.d = new m46(fs4Var, (byte) 3);
        fs4Var.b = gueVar;
        fs4Var.a = (long) (an.x0() * 250.0f * 1.1f);
        this.f = fs4Var;
        this.s = (byte) 1;
        this.y = new daf(this, (byte) 0);
        this.h = runnable;
        this.a = new bg4(0, new l8b(this, runnable, 0 == true ? 1 : 0, (byte) 10), kb.w, 250L);
    }

    @Override // t8f
    public final void V() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new daf(this, (byte) 1));
        }
    }

    @Override // t8f
    public final View X() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        pp ppVar = this.e;
        if (!z2 && z) {
            this.n = true;
            ppVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        ppVar.e();
    }

    public final float c() {
        u8f u8fVar = this.H;
        cie cieVar = this.d;
        return (u8fVar == null || this.K <= 0) ? cieVar.d.a : Math.max(this.J, cieVar.d.a);
    }

    public final float d() {
        u8f u8fVar = this.H;
        cie cieVar = this.c;
        return (u8fVar == null || this.K <= 0) ? cieVar.d.a : Math.max(this.J, cieVar.d.a);
    }

    public final int e() {
        return (this.H == null || this.K <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.J, Math.max(f(527).d, this.w));
    }

    public final t26 f(int i) {
        w9f w9fVar = this.r;
        return w9fVar != null ? w9fVar.a.f(i) : t26.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        an.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + an.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            daf dafVar = this.y;
            an.r(dafVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                an.i3(dafVar, 1000L);
            }
        }
    }

    public final void j(w9f w9fVar) {
        k(w9fVar, this.r != null);
    }

    public final void k(w9f w9fVar, boolean z) {
        t26 t26Var;
        t26 t26Var2;
        int i;
        bg4 bg4Var;
        w9f b = b(w9fVar);
        this.r = b;
        if (b != null) {
            t9f t9fVar = b.a;
            t26Var = t26.a(t9fVar.f(647), t9fVar.g(647));
            t26Var2 = t9fVar.f(8);
        } else {
            t26Var = t26.e;
            t26Var2 = t26Var;
        }
        fs4 fs4Var = this.f;
        la6 la6Var = (la6) fs4Var.c;
        boolean z2 = t26Var2.d > 0;
        la6 la6Var2 = !z ? z2 ? la6.d : la6.a : z2 ? la6.c : la6.b;
        if (la6Var != la6Var2) {
            fs4Var.a(la6Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && t26Var2.d > 0) {
            this.w = 0;
        }
        t26 a = t26.a(t26Var2, t26.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        t26 a2 = t26.a(t26Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        bg4 bg4Var2 = this.a;
        cie cieVar = this.d;
        cie cieVar2 = this.c;
        bie bieVar = this.b;
        if (z) {
            if (bieVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                bg4Var = bg4Var2;
            } else {
                bg4Var = bg4Var2;
                i = i7;
                if (!cieVar2.b(i9, i8, i7, i6) && !cieVar.b(i4, i3, i2, i5)) {
                    if (la6Var != la6Var2) {
                        runnable.run();
                    }
                }
            }
            bg4Var.b();
            bieVar.c(false);
            cieVar2.c(false);
            cieVar.c(false);
            bieVar.c = i5 > 0 ? 1.0f : 0.0f;
            cieVar2.e(i9, i8, i, i6);
            cieVar.e(i4, i3, i2, i5);
            bg4 bg4Var3 = bg4Var;
            bg4Var3.c(0.0f);
            bg4Var3.a(1.0f);
        } else {
            bg4Var2.b();
            bieVar.d(i5 > 0 ? 1.0f : 0.0f);
            cieVar2.d(i9, i8, i7, i6);
            cieVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // t8f
    public final void q(w9f w9fVar) {
        w9f b = b(w9fVar);
        this.J = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // t8f
    public final void y() {
        this.K++;
    }

    public w9f b(w9f w9fVar) {
        return w9fVar;
    }
}
