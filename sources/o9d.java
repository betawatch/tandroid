// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class o9d implements l9d, k9d, b8d {
    public c8d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ua4 a;
    public final bjc b = new bjc(0.0f);
    public final cjc c = new cjc();
    public final cjc d = new cjc();
    public final bo e = new bo((int[]) null);
    public final km4 f;
    public final Runnable h;
    public boolean n;
    public e9d r;
    public byte s;
    public int w;
    public int x;
    public final n9d y;

    public o9d(Runnable runnable) {
        byte b = 0;
        m9d m9dVar = new m9d(this, (byte) 0);
        km4 km4Var = new km4();
        km4Var.c = o16.a;
        km4Var.d = new rc5(km4Var, (byte) 23);
        km4Var.b = m9dVar;
        Typeface typeface = ol.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        km4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = km4Var;
        this.s = (byte) 1;
        this.y = new n9d(this, b);
        this.h = runnable;
        this.a = new ua4(0, new qib(this, runnable, (byte) 8), hb.w, 250L);
    }

    @Override // b8d
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new n9d(this, (byte) 1));
        }
    }

    @Override // b8d
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        bo boVar = this.e;
        if (!z2 && z) {
            this.n = true;
            boVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        boVar.e();
    }

    public final float c() {
        c8d c8dVar = this.E;
        cjc cjcVar = this.d;
        return (c8dVar == null || this.H <= 0) ? cjcVar.d.a : Math.max(this.G, cjcVar.d.a);
    }

    public final float d() {
        c8d c8dVar = this.E;
        cjc cjcVar = this.c;
        return (c8dVar == null || this.H <= 0) ? cjcVar.d.a : Math.max(this.G, cjcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final fu5 f(int i) {
        e9d e9dVar = this.r;
        return e9dVar != null ? e9dVar.a.f(i) : fu5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        ol.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + ol.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            n9d n9dVar = this.y;
            ol.r(n9dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                ol.e3(n9dVar, 1000L);
            }
        }
    }

    public final void j(e9d e9dVar) {
        k(e9dVar, this.r != null);
    }

    public final void k(e9d e9dVar, boolean z) {
        fu5 fu5Var;
        fu5 fu5Var2;
        int i;
        ua4 ua4Var;
        e9d b = b(e9dVar);
        this.r = b;
        if (b != null) {
            b9d b9dVar = b.a;
            fu5Var = fu5.a(b9dVar.f(647), b9dVar.g(647));
            fu5Var2 = b9dVar.f(8);
        } else {
            fu5Var = fu5.e;
            fu5Var2 = fu5Var;
        }
        km4 km4Var = this.f;
        o16 o16Var = (o16) km4Var.c;
        boolean z2 = fu5Var2.d > 0;
        o16 o16Var2 = !z ? z2 ? o16.d : o16.a : z2 ? o16.c : o16.b;
        if (o16Var != o16Var2) {
            km4Var.a(o16Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && fu5Var2.d > 0) {
            this.w = 0;
        }
        fu5 a = fu5.a(fu5Var2, fu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        fu5 a2 = fu5.a(fu5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ua4 ua4Var2 = this.a;
        cjc cjcVar = this.d;
        cjc cjcVar2 = this.c;
        bjc bjcVar = this.b;
        if (z) {
            if (bjcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ua4Var = ua4Var2;
            } else {
                ua4Var = ua4Var2;
                i = i7;
                if (!cjcVar2.b(i9, i8, i7, i6) && !cjcVar.b(i4, i3, i2, i5)) {
                    if (o16Var != o16Var2) {
                        runnable.run();
                    }
                }
            }
            ua4Var.b();
            bjcVar.c(false);
            cjcVar2.c(false);
            cjcVar.c(false);
            bjcVar.c = i5 > 0 ? 1.0f : 0.0f;
            cjcVar2.e(i9, i8, i, i6);
            cjcVar.e(i4, i3, i2, i5);
            ua4 ua4Var3 = ua4Var;
            ua4Var3.c(0.0f);
            ua4Var3.a(1.0f);
        } else {
            ua4Var2.b();
            bjcVar.d(i5 > 0 ? 1.0f : 0.0f);
            cjcVar2.d(i9, i8, i7, i6);
            cjcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // b8d
    public final void p(e9d e9dVar) {
        e9d b = b(e9dVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // b8d
    public final void w() {
        this.H++;
    }

    public e9d b(e9d e9dVar) {
        return e9dVar;
    }
}
