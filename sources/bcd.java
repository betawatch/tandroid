// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class bcd implements ybd, xbd, pad {
    public qad E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final bb4 a;
    public final rlc b = new rlc(0.0f);
    public final slc c = new slc();
    public final slc d = new slc();
    public final po e = new po((int[]) null);
    public final zm4 f;
    public final Runnable h;
    public boolean n;
    public sbd r;
    public byte s;
    public int w;
    public int x;
    public final acd y;

    public bcd(Runnable runnable) {
        byte b = 0;
        zbd zbdVar = new zbd(this, (byte) 0);
        zm4 zm4Var = new zm4();
        zm4Var.c = i36.a;
        zm4Var.d = new k75(zm4Var, (byte) 28);
        zm4Var.b = zbdVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        zm4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = zm4Var;
        this.s = (byte) 1;
        this.y = new acd(this, b);
        this.h = runnable;
        this.a = new bb4(0, new vec(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override // pad
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new acd(this, (byte) 1));
        }
    }

    @Override // pad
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
        qad qadVar = this.E;
        slc slcVar = this.d;
        return (qadVar == null || this.H <= 0) ? slcVar.d.a : Math.max(this.G, slcVar.d.a);
    }

    public final float d() {
        qad qadVar = this.E;
        slc slcVar = this.c;
        return (qadVar == null || this.H <= 0) ? slcVar.d.a : Math.max(this.G, slcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final yv5 f(int i) {
        sbd sbdVar = this.r;
        return sbdVar != null ? sbdVar.a.f(i) : yv5.e;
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
            acd acdVar = this.y;
            bm.r(acdVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                bm.g3(acdVar, 1000L);
            }
        }
    }

    public final void j(sbd sbdVar) {
        k(sbdVar, this.r != null);
    }

    public final void k(sbd sbdVar, boolean z) {
        yv5 yv5Var;
        yv5 yv5Var2;
        int i;
        bb4 bb4Var;
        sbd b = b(sbdVar);
        this.r = b;
        if (b != null) {
            pbd pbdVar = b.a;
            yv5Var = yv5.a(pbdVar.f(647), pbdVar.g(647));
            yv5Var2 = pbdVar.f(8);
        } else {
            yv5Var = yv5.e;
            yv5Var2 = yv5Var;
        }
        zm4 zm4Var = this.f;
        i36 i36Var = (i36) zm4Var.c;
        boolean z2 = yv5Var2.d > 0;
        i36 i36Var2 = !z ? z2 ? i36.d : i36.a : z2 ? i36.c : i36.b;
        if (i36Var != i36Var2) {
            zm4Var.a(i36Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && yv5Var2.d > 0) {
            this.w = 0;
        }
        yv5 a = yv5.a(yv5Var2, yv5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        yv5 a2 = yv5.a(yv5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        bb4 bb4Var2 = this.a;
        slc slcVar = this.d;
        slc slcVar2 = this.c;
        rlc rlcVar = this.b;
        if (z) {
            if (rlcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                bb4Var = bb4Var2;
            } else {
                bb4Var = bb4Var2;
                i = i7;
                if (!slcVar2.b(i9, i8, i7, i6) && !slcVar.b(i4, i3, i2, i5)) {
                    if (i36Var != i36Var2) {
                        runnable.run();
                    }
                }
            }
            bb4Var.b();
            rlcVar.c(false);
            slcVar2.c(false);
            slcVar.c(false);
            rlcVar.c = i5 > 0 ? 1.0f : 0.0f;
            slcVar2.e(i9, i8, i, i6);
            slcVar.e(i4, i3, i2, i5);
            bb4 bb4Var3 = bb4Var;
            bb4Var3.c(0.0f);
            bb4Var3.a(1.0f);
        } else {
            bb4Var2.b();
            rlcVar.d(i5 > 0 ? 1.0f : 0.0f);
            slcVar2.d(i9, i8, i7, i6);
            slcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // pad
    public final void p(sbd sbdVar) {
        sbd b = b(sbdVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // pad
    public final void x() {
        this.H++;
    }

    public sbd b(sbd sbdVar) {
        return sbdVar;
    }
}
