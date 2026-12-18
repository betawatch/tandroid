// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class kod implements iod, hod, zmd {
    public and H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final ef4 a;
    public final jwc b = new jwc(0.0f);
    public final kwc c = new kwc();
    public final kwc d = new kwc();
    public final ro e = new ro(new int[]{v18.C});
    public final hr4 f;
    public final Runnable h;
    public boolean n;
    public cod r;
    public byte s;
    public int w;
    public int x;
    public final jod y;

    /* JADX WARN: Multi-variable type inference failed */
    public kod(Runnable runnable) {
        pdd pddVar = new pdd(this, (byte) 3);
        hr4 hr4Var = new hr4();
        hr4Var.c = l96.a;
        hr4Var.d = new ff5(hr4Var, (byte) 27);
        hr4Var.b = pddVar;
        Typeface typeface = cm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        hr4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = hr4Var;
        this.s = (byte) 1;
        this.y = new jod(this, (byte) 0);
        this.h = runnable;
        this.a = new ef4(0, new iga(this, runnable, 0 == true ? 1 : 0, (byte) 13), kb.w, 250L);
    }

    @Override // zmd
    public final void V() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new jod(this, (byte) 1));
        }
    }

    @Override // zmd
    public final View X() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        ro roVar = this.e;
        if (!z2 && z) {
            this.n = true;
            roVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        roVar.e();
    }

    public final float c() {
        and andVar = this.H;
        kwc kwcVar = this.d;
        return (andVar == null || this.K <= 0) ? kwcVar.d.a : Math.max(this.J, kwcVar.d.a);
    }

    public final float d() {
        and andVar = this.H;
        kwc kwcVar = this.c;
        return (andVar == null || this.K <= 0) ? kwcVar.d.a : Math.max(this.J, kwcVar.d.a);
    }

    public final int e() {
        return (this.H == null || this.K <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.J, Math.max(f(527).d, this.w));
    }

    public final u16 f(int i) {
        cod codVar = this.r;
        return codVar != null ? codVar.a.f(i) : u16.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        cm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + cm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            jod jodVar = this.y;
            cm.r(jodVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                cm.g3(jodVar, 1000L);
            }
        }
    }

    public final void j(cod codVar) {
        k(codVar, this.r != null);
    }

    public final void k(cod codVar, boolean z) {
        u16 u16Var;
        u16 u16Var2;
        int i;
        ef4 ef4Var;
        cod b = b(codVar);
        this.r = b;
        if (b != null) {
            znd zndVar = b.a;
            u16Var = u16.a(zndVar.f(647), zndVar.g(647));
            u16Var2 = zndVar.f(8);
        } else {
            u16Var = u16.e;
            u16Var2 = u16Var;
        }
        hr4 hr4Var = this.f;
        l96 l96Var = (l96) hr4Var.c;
        boolean z2 = u16Var2.d > 0;
        l96 l96Var2 = !z ? z2 ? l96.d : l96.a : z2 ? l96.c : l96.b;
        if (l96Var != l96Var2) {
            hr4Var.a(l96Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && u16Var2.d > 0) {
            this.w = 0;
        }
        u16 a = u16.a(u16Var2, u16.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        u16 a2 = u16.a(u16Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ef4 ef4Var2 = this.a;
        kwc kwcVar = this.d;
        kwc kwcVar2 = this.c;
        jwc jwcVar = this.b;
        if (z) {
            if (jwcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ef4Var = ef4Var2;
            } else {
                ef4Var = ef4Var2;
                i = i7;
                if (!kwcVar2.b(i9, i8, i7, i6) && !kwcVar.b(i4, i3, i2, i5)) {
                    if (l96Var != l96Var2) {
                        runnable.run();
                    }
                }
            }
            ef4Var.b();
            jwcVar.c(false);
            kwcVar2.c(false);
            kwcVar.c(false);
            jwcVar.c = i5 > 0 ? 1.0f : 0.0f;
            kwcVar2.e(i9, i8, i, i6);
            kwcVar.e(i4, i3, i2, i5);
            ef4 ef4Var3 = ef4Var;
            ef4Var3.c(0.0f);
            ef4Var3.a(1.0f);
        } else {
            ef4Var2.b();
            jwcVar.d(i5 > 0 ? 1.0f : 0.0f);
            kwcVar2.d(i9, i8, i7, i6);
            kwcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // zmd
    public final void q(cod codVar) {
        cod b = b(codVar);
        this.J = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // zmd
    public final void y() {
        this.K++;
    }

    public cod b(cod codVar) {
        return codVar;
    }
}
