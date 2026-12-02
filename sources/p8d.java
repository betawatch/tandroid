// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class p8d implements m8d, l8d, c7d {
    public d7d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final z94 a;
    public final gic b = new gic(0.0f);
    public final hic c = new hic();
    public final hic d = new hic();
    public final on e = new on((int[]) null);
    public final pl4 f;
    public final Runnable h;
    public boolean n;
    public f8d r;
    public byte s;
    public int w;
    public int x;
    public final o8d y;

    public p8d(Runnable runnable) {
        byte b = 0;
        n8d n8dVar = new n8d(this, (byte) 0);
        pl4 pl4Var = new pl4();
        pl4Var.c = t06.a;
        pl4Var.d = new tb5(pl4Var, (byte) 24);
        pl4Var.b = n8dVar;
        Typeface typeface = gl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        pl4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = pl4Var;
        this.s = (byte) 1;
        this.y = new o8d(this, b);
        this.h = runnable;
        this.a = new z94(0, new qob(this, runnable, (byte) 5), gb.w, 250L);
    }

    @Override // c7d
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new o8d(this, (byte) 1));
        }
    }

    @Override // c7d
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        on onVar = this.e;
        if (!z2 && z) {
            this.n = true;
            onVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        onVar.e();
    }

    public final float c() {
        d7d d7dVar = this.E;
        hic hicVar = this.d;
        return (d7dVar == null || this.H <= 0) ? hicVar.d.a : Math.max(this.G, hicVar.d.a);
    }

    public final float d() {
        d7d d7dVar = this.E;
        hic hicVar = this.c;
        return (d7dVar == null || this.H <= 0) ? hicVar.d.a : Math.max(this.G, hicVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final kt5 f(int i) {
        f8d f8dVar = this.r;
        return f8dVar != null ? f8dVar.a.f(i) : kt5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        gl.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + gl.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            o8d o8dVar = this.y;
            gl.r(o8dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                gl.e3(o8dVar, 1000L);
            }
        }
    }

    public final void j(f8d f8dVar) {
        k(f8dVar, this.r != null);
    }

    public final void k(f8d f8dVar, boolean z) {
        kt5 kt5Var;
        kt5 kt5Var2;
        int i;
        z94 z94Var;
        f8d b = b(f8dVar);
        this.r = b;
        if (b != null) {
            c8d c8dVar = b.a;
            kt5Var = kt5.a(c8dVar.f(647), c8dVar.g(647));
            kt5Var2 = c8dVar.f(8);
        } else {
            kt5Var = kt5.e;
            kt5Var2 = kt5Var;
        }
        pl4 pl4Var = this.f;
        t06 t06Var = (t06) pl4Var.c;
        boolean z2 = kt5Var2.d > 0;
        t06 t06Var2 = !z ? z2 ? t06.d : t06.a : z2 ? t06.c : t06.b;
        if (t06Var != t06Var2) {
            pl4Var.a(t06Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && kt5Var2.d > 0) {
            this.w = 0;
        }
        kt5 a = kt5.a(kt5Var2, kt5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        kt5 a2 = kt5.a(kt5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        z94 z94Var2 = this.a;
        hic hicVar = this.d;
        hic hicVar2 = this.c;
        gic gicVar = this.b;
        if (z) {
            if (gicVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                z94Var = z94Var2;
            } else {
                z94Var = z94Var2;
                i = i7;
                if (!hicVar2.b(i9, i8, i7, i6) && !hicVar.b(i4, i3, i2, i5)) {
                    if (t06Var != t06Var2) {
                        runnable.run();
                    }
                }
            }
            z94Var.b();
            gicVar.c(false);
            hicVar2.c(false);
            hicVar.c(false);
            gicVar.c = i5 > 0 ? 1.0f : 0.0f;
            hicVar2.e(i9, i8, i, i6);
            hicVar.e(i4, i3, i2, i5);
            z94 z94Var3 = z94Var;
            z94Var3.c(0.0f);
            z94Var3.a(1.0f);
        } else {
            z94Var2.b();
            gicVar.d(i5 > 0 ? 1.0f : 0.0f);
            hicVar2.d(i9, i8, i7, i6);
            hicVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // c7d
    public final void o(f8d f8dVar) {
        f8d b = b(f8dVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // c7d
    public final void w() {
        this.H++;
    }

    public f8d b(f8d f8dVar) {
        return f8dVar;
    }
}
