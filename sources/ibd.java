// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ibd implements gbd, fbd, w9d {
    public x9d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final xa4 a;
    public final xkc b = new xkc(0.0f);
    public final ykc c = new ykc();
    public final ykc d = new ykc();
    public final io e = new io((int[]) null);
    public final vm4 f;
    public final Runnable h;
    public boolean n;
    public zad r;
    public byte s;
    public int w;
    public int x;
    public final hbd y;

    public ibd(Runnable runnable) {
        ax9 ax9Var = new ax9(this, (byte) 29);
        vm4 vm4Var = new vm4();
        vm4Var.c = d26.a;
        vm4Var.d = new dd5(vm4Var, (byte) 24);
        vm4Var.b = ax9Var;
        Typeface typeface = ul.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        vm4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = vm4Var;
        this.s = (byte) 1;
        this.y = new hbd(this, (byte) 0);
        this.h = runnable;
        this.a = new xa4(0, new bec(this, runnable, (byte) 6), jb.w, 250L);
    }

    @Override // w9d
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new hbd(this, (byte) 1));
        }
    }

    @Override // w9d
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        io ioVar = this.e;
        if (!z2 && z) {
            this.n = true;
            ioVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        ioVar.e();
    }

    public final float c() {
        x9d x9dVar = this.E;
        ykc ykcVar = this.d;
        return (x9dVar == null || this.H <= 0) ? ykcVar.d.a : Math.max(this.G, ykcVar.d.a);
    }

    public final float d() {
        x9d x9dVar = this.E;
        ykc ykcVar = this.c;
        return (x9dVar == null || this.H <= 0) ? ykcVar.d.a : Math.max(this.G, ykcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final uu5 f(int i) {
        zad zadVar = this.r;
        return zadVar != null ? zadVar.a.f(i) : uu5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        ul.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + ul.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            hbd hbdVar = this.y;
            ul.r(hbdVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                ul.f3(hbdVar, 1000L);
            }
        }
    }

    public final void j(zad zadVar) {
        k(zadVar, this.r != null);
    }

    public final void k(zad zadVar, boolean z) {
        uu5 uu5Var;
        uu5 uu5Var2;
        int i;
        xa4 xa4Var;
        zad b = b(zadVar);
        this.r = b;
        if (b != null) {
            wad wadVar = b.a;
            uu5Var = uu5.a(wadVar.f(647), wadVar.g(647));
            uu5Var2 = wadVar.f(8);
        } else {
            uu5Var = uu5.e;
            uu5Var2 = uu5Var;
        }
        vm4 vm4Var = this.f;
        d26 d26Var = (d26) vm4Var.c;
        boolean z2 = uu5Var2.d > 0;
        d26 d26Var2 = !z ? z2 ? d26.d : d26.a : z2 ? d26.c : d26.b;
        if (d26Var != d26Var2) {
            vm4Var.a(d26Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && uu5Var2.d > 0) {
            this.w = 0;
        }
        uu5 a = uu5.a(uu5Var2, uu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        uu5 a2 = uu5.a(uu5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        xa4 xa4Var2 = this.a;
        ykc ykcVar = this.d;
        ykc ykcVar2 = this.c;
        xkc xkcVar = this.b;
        if (z) {
            if (xkcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                xa4Var = xa4Var2;
            } else {
                xa4Var = xa4Var2;
                i = i7;
                if (!ykcVar2.b(i9, i8, i7, i6) && !ykcVar.b(i4, i3, i2, i5)) {
                    if (d26Var != d26Var2) {
                        runnable.run();
                    }
                }
            }
            xa4Var.b();
            xkcVar.c(false);
            ykcVar2.c(false);
            ykcVar.c(false);
            xkcVar.c = i5 > 0 ? 1.0f : 0.0f;
            ykcVar2.e(i9, i8, i, i6);
            ykcVar.e(i4, i3, i2, i5);
            xa4 xa4Var3 = xa4Var;
            xa4Var3.c(0.0f);
            xa4Var3.a(1.0f);
        } else {
            xa4Var2.b();
            xkcVar.d(i5 > 0 ? 1.0f : 0.0f);
            ykcVar2.d(i9, i8, i7, i6);
            ykcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // w9d
    public final void p(zad zadVar) {
        zad b = b(zadVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // w9d
    public final void x() {
        this.H++;
    }

    public zad b(zad zadVar) {
        return zadVar;
    }
}
