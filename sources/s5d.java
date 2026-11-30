// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class s5d implements p5d, o5d, f4d {
    public g4d E;
    public View F;
    public int G;
    public int H;
    public final c94 a;
    public final rfc b = new rfc(0.0f);
    public final sfc c = new sfc();
    public final sfc d = new sfc();
    public final on e = new on(null);
    public final nk4 f;
    public final Runnable h;
    public boolean n;
    public i5d r;
    public byte s;
    public int w;
    public int x;
    public final r5d y;

    public s5d(Runnable runnable) {
        byte b = 0;
        q5d q5dVar = new q5d(this, (byte) 0);
        nk4 nk4Var = new nk4();
        nk4Var.c = ty5.a;
        nk4Var.d = new ib5(nk4Var, (byte) 19);
        nk4Var.b = q5dVar;
        Typeface typeface = gl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        nk4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = nk4Var;
        this.s = (byte) 1;
        this.y = new r5d(this, b);
        this.h = runnable;
        this.a = new c94(0, new qkc(this, runnable, (byte) 3), gb.w, 250L);
    }

    @Override // f4d
    public final void O() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new r5d(this, (byte) 1));
        }
    }

    @Override // f4d
    public final View Q() {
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
        g4d g4dVar = this.E;
        sfc sfcVar = this.d;
        return (g4dVar == null || this.H <= 0) ? sfcVar.d.a : Math.max(this.G, sfcVar.d.a);
    }

    public final float d() {
        g4d g4dVar = this.E;
        sfc sfcVar = this.c;
        return (g4dVar == null || this.H <= 0) ? sfcVar.d.a : Math.max(this.G, sfcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final lr5 f(int i) {
        i5d i5dVar = this.r;
        return i5dVar != null ? i5dVar.a.f(i) : lr5.e;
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
            r5d r5dVar = this.y;
            gl.r(r5dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                gl.e3(r5dVar, 1000L);
            }
        }
    }

    public final void j(i5d i5dVar) {
        k(i5dVar, this.r != null);
    }

    public final void k(i5d i5dVar, boolean z) {
        lr5 lr5Var;
        lr5 lr5Var2;
        int i;
        c94 c94Var;
        i5d b = b(i5dVar);
        this.r = b;
        if (b != null) {
            f5d f5dVar = b.a;
            lr5Var = lr5.a(f5dVar.f(647), f5dVar.g(647));
            lr5Var2 = f5dVar.f(8);
        } else {
            lr5Var = lr5.e;
            lr5Var2 = lr5Var;
        }
        nk4 nk4Var = this.f;
        ty5 ty5Var = (ty5) nk4Var.c;
        boolean z2 = lr5Var2.d > 0;
        ty5 ty5Var2 = !z ? z2 ? ty5.d : ty5.a : z2 ? ty5.c : ty5.b;
        if (ty5Var != ty5Var2) {
            nk4Var.a(ty5Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && lr5Var2.d > 0) {
            this.w = 0;
        }
        lr5 a = lr5.a(lr5Var2, lr5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        lr5 a2 = lr5.a(lr5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        c94 c94Var2 = this.a;
        sfc sfcVar = this.d;
        sfc sfcVar2 = this.c;
        rfc rfcVar = this.b;
        if (z) {
            if (rfcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                c94Var = c94Var2;
            } else {
                c94Var = c94Var2;
                i = i7;
                if (!sfcVar2.b(i9, i8, i7, i6) && !sfcVar.b(i4, i3, i2, i5)) {
                    if (ty5Var != ty5Var2) {
                        runnable.run();
                    }
                }
            }
            c94Var.b();
            rfcVar.c(false);
            sfcVar2.c(false);
            sfcVar.c(false);
            rfcVar.c = i5 > 0 ? 1.0f : 0.0f;
            sfcVar2.e(i9, i8, i, i6);
            sfcVar.e(i4, i3, i2, i5);
            c94 c94Var3 = c94Var;
            c94Var3.c(0.0f);
            c94Var3.a(1.0f);
        } else {
            c94Var2.b();
            rfcVar.d(i5 > 0 ? 1.0f : 0.0f);
            sfcVar2.d(i9, i8, i7, i6);
            sfcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // f4d
    public final void o(i5d i5dVar) {
        i5d b = b(i5dVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // f4d
    public final void w() {
        this.H++;
    }

    public i5d b(i5d i5dVar) {
        return i5dVar;
    }
}
