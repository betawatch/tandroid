// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class k7d implements h7d, g7d, x5d {
    public y5d E;
    public View F;
    public int G;
    public int H;
    public final e94 a;
    public final ygc b = new ygc(0.0f);
    public final zgc c = new zgc();
    public final zgc d = new zgc();
    public final pn e = new pn((int[]) null);
    public final sk4 f;
    public final Runnable h;
    public boolean n;
    public a7d r;
    public byte s;
    public int w;
    public int x;
    public final j7d y;

    public k7d(Runnable runnable) {
        byte b = 0;
        i7d i7dVar = new i7d(this, (byte) 0);
        sk4 sk4Var = new sk4();
        sk4Var.c = wz5.a;
        sk4Var.d = new ub5(sk4Var, (byte) 21);
        sk4Var.b = i7dVar;
        Typeface typeface = hl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        sk4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = sk4Var;
        this.s = (byte) 1;
        this.y = new j7d(this, b);
        this.h = runnable;
        this.a = new e94(0, new ylc(this, runnable, (byte) 3), hb.w, 250L);
    }

    @Override // x5d
    public final void O() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new j7d(this, (byte) 1));
        }
    }

    @Override // x5d
    public final View Q() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        pn pnVar = this.e;
        if (!z2 && z) {
            this.n = true;
            pnVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        pnVar.e();
    }

    public final float c() {
        y5d y5dVar = this.E;
        zgc zgcVar = this.d;
        return (y5dVar == null || this.H <= 0) ? zgcVar.d.a : Math.max(this.G, zgcVar.d.a);
    }

    public final float d() {
        y5d y5dVar = this.E;
        zgc zgcVar = this.c;
        return (y5dVar == null || this.H <= 0) ? zgcVar.d.a : Math.max(this.G, zgcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final os5 f(int i) {
        a7d a7dVar = this.r;
        return a7dVar != null ? a7dVar.a.f(i) : os5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        hl.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + hl.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            j7d j7dVar = this.y;
            hl.r(j7dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                hl.e3(j7dVar, 1000L);
            }
        }
    }

    public final void j(a7d a7dVar) {
        k(a7dVar, this.r != null);
    }

    public final void k(a7d a7dVar, boolean z) {
        os5 os5Var;
        os5 os5Var2;
        int i;
        e94 e94Var;
        a7d b = b(a7dVar);
        this.r = b;
        if (b != null) {
            x6d x6dVar = b.a;
            os5Var = os5.a(x6dVar.f(647), x6dVar.g(647));
            os5Var2 = x6dVar.f(8);
        } else {
            os5Var = os5.e;
            os5Var2 = os5Var;
        }
        sk4 sk4Var = this.f;
        wz5 wz5Var = (wz5) sk4Var.c;
        boolean z2 = os5Var2.d > 0;
        wz5 wz5Var2 = !z ? z2 ? wz5.d : wz5.a : z2 ? wz5.c : wz5.b;
        if (wz5Var != wz5Var2) {
            sk4Var.a(wz5Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && os5Var2.d > 0) {
            this.w = 0;
        }
        os5 a = os5.a(os5Var2, os5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        os5 a2 = os5.a(os5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        e94 e94Var2 = this.a;
        zgc zgcVar = this.d;
        zgc zgcVar2 = this.c;
        ygc ygcVar = this.b;
        if (z) {
            if (ygcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                e94Var = e94Var2;
            } else {
                e94Var = e94Var2;
                i = i7;
                if (!zgcVar2.b(i9, i8, i7, i6) && !zgcVar.b(i4, i3, i2, i5)) {
                    if (wz5Var != wz5Var2) {
                        runnable.run();
                    }
                }
            }
            e94Var.b();
            ygcVar.c(false);
            zgcVar2.c(false);
            zgcVar.c(false);
            ygcVar.c = i5 > 0 ? 1.0f : 0.0f;
            zgcVar2.e(i9, i8, i, i6);
            zgcVar.e(i4, i3, i2, i5);
            e94 e94Var3 = e94Var;
            e94Var3.c(0.0f);
            e94Var3.a(1.0f);
        } else {
            e94Var2.b();
            ygcVar.d(i5 > 0 ? 1.0f : 0.0f);
            zgcVar2.d(i9, i8, i7, i6);
            zgcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // x5d
    public final void o(a7d a7dVar) {
        a7d b = b(a7dVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // x5d
    public final void v() {
        this.H++;
    }

    public a7d b(a7d a7dVar) {
        return a7dVar;
    }
}
