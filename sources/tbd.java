// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class tbd implements qbd, pbd, had {
    public iad E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ab4 a;
    public final ilc b = new ilc(0.0f);
    public final jlc c = new jlc();
    public final jlc d = new jlc();
    public final po e = new po(new int[]{ru7.C});
    public final ym4 f;
    public final Runnable h;
    public boolean n;
    public kbd r;
    public byte s;
    public int w;
    public int x;
    public final sbd y;

    public tbd(Runnable runnable) {
        byte b = 0;
        rbd rbdVar = new rbd(this, (byte) 0);
        ym4 ym4Var = new ym4();
        ym4Var.c = g36.a;
        ym4Var.d = new cb5(ym4Var, (byte) 26);
        ym4Var.b = rbdVar;
        Typeface typeface = am.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        ym4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = ym4Var;
        this.s = (byte) 1;
        this.y = new sbd(this, b);
        this.h = runnable;
        this.a = new ab4(0, new qec(this, runnable, (byte) 6), jb.w, 250L);
    }

    @Override // had
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new sbd(this, (byte) 1));
        }
    }

    @Override // had
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        po poVar = this.e;
        if (!z2 && z) {
            this.n = true;
            poVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        poVar.e();
    }

    public final float c() {
        iad iadVar = this.E;
        jlc jlcVar = this.d;
        return (iadVar == null || this.H <= 0) ? jlcVar.d.a : Math.max(this.G, jlcVar.d.a);
    }

    public final float d() {
        iad iadVar = this.E;
        jlc jlcVar = this.c;
        return (iadVar == null || this.H <= 0) ? jlcVar.d.a : Math.max(this.G, jlcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final xv5 f(int i) {
        kbd kbdVar = this.r;
        return kbdVar != null ? kbdVar.a.f(i) : xv5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        am.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + am.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            sbd sbdVar = this.y;
            am.r(sbdVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                am.g3(sbdVar, 1000L);
            }
        }
    }

    public final void j(kbd kbdVar) {
        k(kbdVar, this.r != null);
    }

    public final void k(kbd kbdVar, boolean z) {
        xv5 xv5Var;
        xv5 xv5Var2;
        int i;
        ab4 ab4Var;
        kbd b = b(kbdVar);
        this.r = b;
        if (b != null) {
            hbd hbdVar = b.a;
            xv5Var = xv5.a(hbdVar.f(647), hbdVar.g(647));
            xv5Var2 = hbdVar.f(8);
        } else {
            xv5Var = xv5.e;
            xv5Var2 = xv5Var;
        }
        ym4 ym4Var = this.f;
        g36 g36Var = (g36) ym4Var.c;
        boolean z2 = xv5Var2.d > 0;
        g36 g36Var2 = !z ? z2 ? g36.d : g36.a : z2 ? g36.c : g36.b;
        if (g36Var != g36Var2) {
            ym4Var.a(g36Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && xv5Var2.d > 0) {
            this.w = 0;
        }
        xv5 a = xv5.a(xv5Var2, xv5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        xv5 a2 = xv5.a(xv5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ab4 ab4Var2 = this.a;
        jlc jlcVar = this.d;
        jlc jlcVar2 = this.c;
        ilc ilcVar = this.b;
        if (z) {
            if (ilcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ab4Var = ab4Var2;
            } else {
                ab4Var = ab4Var2;
                i = i7;
                if (!jlcVar2.b(i9, i8, i7, i6) && !jlcVar.b(i4, i3, i2, i5)) {
                    if (g36Var != g36Var2) {
                        runnable.run();
                    }
                }
            }
            ab4Var.b();
            ilcVar.c(false);
            jlcVar2.c(false);
            jlcVar.c(false);
            ilcVar.c = i5 > 0 ? 1.0f : 0.0f;
            jlcVar2.e(i9, i8, i, i6);
            jlcVar.e(i4, i3, i2, i5);
            ab4 ab4Var3 = ab4Var;
            ab4Var3.c(0.0f);
            ab4Var3.a(1.0f);
        } else {
            ab4Var2.b();
            ilcVar.d(i5 > 0 ? 1.0f : 0.0f);
            jlcVar2.d(i9, i8, i7, i6);
            jlcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // had
    public final void p(kbd kbdVar) {
        kbd b = b(kbdVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // had
    public final void x() {
        this.H++;
    }

    public kbd b(kbd kbdVar) {
        return kbdVar;
    }
}
