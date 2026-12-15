// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class mdd implements kdd, jdd, bcd {
    public ccd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ob4 a;
    public final bnc b = new bnc(0.0f);
    public final cnc c = new cnc();
    public final cnc d = new cnc();
    public final qo e = new qo(new int[]{ov7.C});
    public final mn4 f;
    public final Runnable h;
    public boolean n;
    public edd r;
    public byte s;
    public int w;
    public int x;
    public final ldd y;

    /* JADX WARN: Multi-variable type inference failed */
    public mdd(Runnable runnable) {
        x7d x7dVar = new x7d(this, (byte) 1);
        mn4 mn4Var = new mn4();
        mn4Var.c = c46.a;
        mn4Var.d = new ub5(mn4Var, (byte) 27);
        mn4Var.b = x7dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        mn4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = mn4Var;
        this.s = (byte) 1;
        this.y = new ldd(this, (byte) 0);
        this.h = runnable;
        this.a = new ob4(0, new bza(this, runnable, 0 == true ? 1 : 0, (byte) 9), kb.w, 250L);
    }

    @Override // bcd
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new ldd(this, (byte) 1));
        }
    }

    @Override // bcd
    public final View S() {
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
        ccd ccdVar = this.E;
        cnc cncVar = this.d;
        return (ccdVar == null || this.H <= 0) ? cncVar.d.a : Math.max(this.G, cncVar.d.a);
    }

    public final float d() {
        ccd ccdVar = this.E;
        cnc cncVar = this.c;
        return (ccdVar == null || this.H <= 0) ? cncVar.d.a : Math.max(this.G, cncVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final sw5 f(int i) {
        edd eddVar = this.r;
        return eddVar != null ? eddVar.a.f(i) : sw5.e;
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
            ldd lddVar = this.y;
            bm.r(lddVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                bm.g3(lddVar, 1000L);
            }
        }
    }

    public final void j(edd eddVar) {
        k(eddVar, this.r != null);
    }

    public final void k(edd eddVar, boolean z) {
        sw5 sw5Var;
        sw5 sw5Var2;
        int i;
        ob4 ob4Var;
        edd b = b(eddVar);
        this.r = b;
        if (b != null) {
            bdd bddVar = b.a;
            sw5Var = sw5.a(bddVar.f(647), bddVar.g(647));
            sw5Var2 = bddVar.f(8);
        } else {
            sw5Var = sw5.e;
            sw5Var2 = sw5Var;
        }
        mn4 mn4Var = this.f;
        c46 c46Var = (c46) mn4Var.c;
        boolean z2 = sw5Var2.d > 0;
        c46 c46Var2 = !z ? z2 ? c46.d : c46.a : z2 ? c46.c : c46.b;
        if (c46Var != c46Var2) {
            mn4Var.a(c46Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && sw5Var2.d > 0) {
            this.w = 0;
        }
        sw5 a = sw5.a(sw5Var2, sw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        sw5 a2 = sw5.a(sw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ob4 ob4Var2 = this.a;
        cnc cncVar = this.d;
        cnc cncVar2 = this.c;
        bnc bncVar = this.b;
        if (z) {
            if (bncVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ob4Var = ob4Var2;
            } else {
                ob4Var = ob4Var2;
                i = i7;
                if (!cncVar2.b(i9, i8, i7, i6) && !cncVar.b(i4, i3, i2, i5)) {
                    if (c46Var != c46Var2) {
                        runnable.run();
                    }
                }
            }
            ob4Var.b();
            bncVar.c(false);
            cncVar2.c(false);
            cncVar.c(false);
            bncVar.c = i5 > 0 ? 1.0f : 0.0f;
            cncVar2.e(i9, i8, i, i6);
            cncVar.e(i4, i3, i2, i5);
            ob4 ob4Var3 = ob4Var;
            ob4Var3.c(0.0f);
            ob4Var3.a(1.0f);
        } else {
            ob4Var2.b();
            bncVar.d(i5 > 0 ? 1.0f : 0.0f);
            cncVar2.d(i9, i8, i7, i6);
            cncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // bcd
    public final void p(edd eddVar) {
        edd b = b(eddVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // bcd
    public final void x() {
        this.H++;
    }

    public edd b(edd eddVar) {
        return eddVar;
    }
}
