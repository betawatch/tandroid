// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class o8d implements l8d, k8d, b7d {
    public c7d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final aa4 a;
    public final dic b = new dic(0.0f);
    public final eic c = new eic();
    public final eic d = new eic();
    public final on e = new on((int[]) null);
    public final pl4 f;
    public final Runnable h;
    public boolean n;
    public e8d r;
    public byte s;
    public int w;
    public int x;
    public final n8d y;

    public o8d(Runnable runnable) {
        byte b = 0;
        m8d m8dVar = new m8d(this, (byte) 0);
        pl4 pl4Var = new pl4();
        pl4Var.c = u06.a;
        pl4Var.d = new kc5(pl4Var, (byte) 22);
        pl4Var.b = m8dVar;
        Typeface typeface = gl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        pl4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = pl4Var;
        this.s = (byte) 1;
        this.y = new n8d(this, b);
        this.h = runnable;
        this.a = new aa4(0, new pob(this, runnable, (byte) 5), gb.w, 250L);
    }

    @Override // b7d
    public final void P() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new n8d(this, (byte) 1));
        }
    }

    @Override // b7d
    public final View R() {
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
        c7d c7dVar = this.E;
        eic eicVar = this.d;
        return (c7dVar == null || this.H <= 0) ? eicVar.d.a : Math.max(this.G, eicVar.d.a);
    }

    public final float d() {
        c7d c7dVar = this.E;
        eic eicVar = this.c;
        return (c7dVar == null || this.H <= 0) ? eicVar.d.a : Math.max(this.G, eicVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final lt5 f(int i) {
        e8d e8dVar = this.r;
        return e8dVar != null ? e8dVar.a.f(i) : lt5.e;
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
            n8d n8dVar = this.y;
            gl.r(n8dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                gl.e3(n8dVar, 1000L);
            }
        }
    }

    public final void j(e8d e8dVar) {
        k(e8dVar, this.r != null);
    }

    public final void k(e8d e8dVar, boolean z) {
        lt5 lt5Var;
        lt5 lt5Var2;
        int i;
        aa4 aa4Var;
        e8d b = b(e8dVar);
        this.r = b;
        if (b != null) {
            b8d b8dVar = b.a;
            lt5Var = lt5.a(b8dVar.f(647), b8dVar.g(647));
            lt5Var2 = b8dVar.f(8);
        } else {
            lt5Var = lt5.e;
            lt5Var2 = lt5Var;
        }
        pl4 pl4Var = this.f;
        u06 u06Var = (u06) pl4Var.c;
        boolean z2 = lt5Var2.d > 0;
        u06 u06Var2 = !z ? z2 ? u06.d : u06.a : z2 ? u06.c : u06.b;
        if (u06Var != u06Var2) {
            pl4Var.a(u06Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && lt5Var2.d > 0) {
            this.w = 0;
        }
        lt5 a = lt5.a(lt5Var2, lt5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        lt5 a2 = lt5.a(lt5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        aa4 aa4Var2 = this.a;
        eic eicVar = this.d;
        eic eicVar2 = this.c;
        dic dicVar = this.b;
        if (z) {
            if (dicVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                aa4Var = aa4Var2;
            } else {
                aa4Var = aa4Var2;
                i = i7;
                if (!eicVar2.b(i9, i8, i7, i6) && !eicVar.b(i4, i3, i2, i5)) {
                    if (u06Var != u06Var2) {
                        runnable.run();
                    }
                }
            }
            aa4Var.b();
            dicVar.c(false);
            eicVar2.c(false);
            eicVar.c(false);
            dicVar.c = i5 > 0 ? 1.0f : 0.0f;
            eicVar2.e(i9, i8, i, i6);
            eicVar.e(i4, i3, i2, i5);
            aa4 aa4Var3 = aa4Var;
            aa4Var3.c(0.0f);
            aa4Var3.a(1.0f);
        } else {
            aa4Var2.b();
            dicVar.d(i5 > 0 ? 1.0f : 0.0f);
            eicVar2.d(i9, i8, i7, i6);
            eicVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // b7d
    public final void o(e8d e8dVar) {
        e8d b = b(e8dVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // b7d
    public final void w() {
        this.H++;
    }

    public e8d b(e8d e8dVar) {
        return e8dVar;
    }
}
