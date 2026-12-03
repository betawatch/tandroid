// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class n9d implements k9d, j9d, a8d {
    public b8d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ta4 a;
    public final ajc b = new ajc(0.0f);
    public final bjc c = new bjc();
    public final bjc d = new bjc();
    public final bo e = new bo((int[]) null);
    public final jm4 f;
    public final Runnable h;
    public boolean n;
    public d9d r;
    public byte s;
    public int w;
    public int x;
    public final m9d y;

    public n9d(Runnable runnable) {
        byte b = 0;
        l9d l9dVar = new l9d(this, (byte) 0);
        jm4 jm4Var = new jm4();
        jm4Var.c = n16.a;
        jm4Var.d = new qc5(jm4Var, (byte) 23);
        jm4Var.b = l9dVar;
        Typeface typeface = ol.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        jm4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = jm4Var;
        this.s = (byte) 1;
        this.y = new m9d(this, b);
        this.h = runnable;
        this.a = new ta4(0, new pib(this, runnable, (byte) 8), hb.w, 250L);
    }

    @Override // a8d
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new m9d(this, (byte) 1));
        }
    }

    @Override // a8d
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
        b8d b8dVar = this.E;
        bjc bjcVar = this.d;
        return (b8dVar == null || this.H <= 0) ? bjcVar.d.a : Math.max(this.G, bjcVar.d.a);
    }

    public final float d() {
        b8d b8dVar = this.E;
        bjc bjcVar = this.c;
        return (b8dVar == null || this.H <= 0) ? bjcVar.d.a : Math.max(this.G, bjcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final eu5 f(int i) {
        d9d d9dVar = this.r;
        return d9dVar != null ? d9dVar.a.f(i) : eu5.e;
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
            m9d m9dVar = this.y;
            ol.r(m9dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                ol.e3(m9dVar, 1000L);
            }
        }
    }

    public final void j(d9d d9dVar) {
        k(d9dVar, this.r != null);
    }

    public final void k(d9d d9dVar, boolean z) {
        eu5 eu5Var;
        eu5 eu5Var2;
        int i;
        ta4 ta4Var;
        d9d b = b(d9dVar);
        this.r = b;
        if (b != null) {
            a9d a9dVar = b.a;
            eu5Var = eu5.a(a9dVar.f(647), a9dVar.g(647));
            eu5Var2 = a9dVar.f(8);
        } else {
            eu5Var = eu5.e;
            eu5Var2 = eu5Var;
        }
        jm4 jm4Var = this.f;
        n16 n16Var = (n16) jm4Var.c;
        boolean z2 = eu5Var2.d > 0;
        n16 n16Var2 = !z ? z2 ? n16.d : n16.a : z2 ? n16.c : n16.b;
        if (n16Var != n16Var2) {
            jm4Var.a(n16Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && eu5Var2.d > 0) {
            this.w = 0;
        }
        eu5 a = eu5.a(eu5Var2, eu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        eu5 a2 = eu5.a(eu5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ta4 ta4Var2 = this.a;
        bjc bjcVar = this.d;
        bjc bjcVar2 = this.c;
        ajc ajcVar = this.b;
        if (z) {
            if (ajcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ta4Var = ta4Var2;
            } else {
                ta4Var = ta4Var2;
                i = i7;
                if (!bjcVar2.b(i9, i8, i7, i6) && !bjcVar.b(i4, i3, i2, i5)) {
                    if (n16Var != n16Var2) {
                        runnable.run();
                    }
                }
            }
            ta4Var.b();
            ajcVar.c(false);
            bjcVar2.c(false);
            bjcVar.c(false);
            ajcVar.c = i5 > 0 ? 1.0f : 0.0f;
            bjcVar2.e(i9, i8, i, i6);
            bjcVar.e(i4, i3, i2, i5);
            ta4 ta4Var3 = ta4Var;
            ta4Var3.c(0.0f);
            ta4Var3.a(1.0f);
        } else {
            ta4Var2.b();
            ajcVar.d(i5 > 0 ? 1.0f : 0.0f);
            bjcVar2.d(i9, i8, i7, i6);
            bjcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // a8d
    public final void p(d9d d9dVar) {
        d9d b = b(d9dVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // a8d
    public final void w() {
        this.H++;
    }

    public d9d b(d9d d9dVar) {
        return d9dVar;
    }
}
