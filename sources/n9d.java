// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class n9d implements k9d, j9d, a8d {
    public b8d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ua4 a;
    public final bjc b = new bjc(0.0f);
    public final cjc c = new cjc();
    public final cjc d = new cjc();
    public final co e = new co((int[]) null);
    public final km4 f;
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
        km4 km4Var = new km4();
        km4Var.c = p16.a;
        km4Var.d = new sc5(km4Var, (byte) 23);
        km4Var.b = l9dVar;
        Typeface typeface = pl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        km4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = km4Var;
        this.s = (byte) 1;
        this.y = new m9d(this, b);
        this.h = runnable;
        this.a = new ua4(0, new qib(this, runnable, (byte) 8), hb.w, 250L);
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
        co coVar = this.e;
        if (!z2 && z) {
            this.n = true;
            coVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        coVar.e();
    }

    public final float c() {
        b8d b8dVar = this.E;
        cjc cjcVar = this.d;
        return (b8dVar == null || this.H <= 0) ? cjcVar.d.a : Math.max(this.G, cjcVar.d.a);
    }

    public final float d() {
        b8d b8dVar = this.E;
        cjc cjcVar = this.c;
        return (b8dVar == null || this.H <= 0) ? cjcVar.d.a : Math.max(this.G, cjcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final gu5 f(int i) {
        d9d d9dVar = this.r;
        return d9dVar != null ? d9dVar.a.f(i) : gu5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        pl.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + pl.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            m9d m9dVar = this.y;
            pl.r(m9dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                pl.f3(m9dVar, 1000L);
            }
        }
    }

    public final void j(d9d d9dVar) {
        k(d9dVar, this.r != null);
    }

    public final void k(d9d d9dVar, boolean z) {
        gu5 gu5Var;
        gu5 gu5Var2;
        int i;
        ua4 ua4Var;
        d9d b = b(d9dVar);
        this.r = b;
        if (b != null) {
            a9d a9dVar = b.a;
            gu5Var = gu5.a(a9dVar.f(647), a9dVar.g(647));
            gu5Var2 = a9dVar.f(8);
        } else {
            gu5Var = gu5.e;
            gu5Var2 = gu5Var;
        }
        km4 km4Var = this.f;
        p16 p16Var = (p16) km4Var.c;
        boolean z2 = gu5Var2.d > 0;
        p16 p16Var2 = !z ? z2 ? p16.d : p16.a : z2 ? p16.c : p16.b;
        if (p16Var != p16Var2) {
            km4Var.a(p16Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && gu5Var2.d > 0) {
            this.w = 0;
        }
        gu5 a = gu5.a(gu5Var2, gu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        gu5 a2 = gu5.a(gu5Var, a);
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
                    if (p16Var != p16Var2) {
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
