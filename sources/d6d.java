// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class d6d implements a6d, z5d, q4d {
    public r4d E;
    public View F;
    public int G;
    public int H;
    public final w94 a;
    public final cgc b = new cgc(0.0f);
    public final dgc c = new dgc();
    public final dgc d = new dgc();
    public final qo e = new qo((int[]) null);
    public final vk4 f;
    public final Runnable h;
    public boolean n;
    public t5d r;
    public byte s;
    public int w;
    public int x;
    public final c6d y;

    public d6d(Runnable runnable) {
        byte b = 0;
        b6d b6dVar = new b6d(this, (byte) 0);
        vk4 vk4Var = new vk4();
        vk4Var.c = oz5.a;
        vk4Var.d = new na5(vk4Var, (byte) 24);
        vk4Var.b = b6dVar;
        Typeface typeface = hm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        vk4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = vk4Var;
        this.s = (byte) 1;
        this.y = new c6d(this, b);
        this.h = runnable;
        this.a = new w94(0, new nmb(this, runnable, (byte) 5), hb.w, 250L);
    }

    @Override // q4d
    public final void P() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new c6d(this, (byte) 1));
        }
    }

    @Override // q4d
    public final View R() {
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
        r4d r4dVar = this.E;
        dgc dgcVar = this.d;
        return (r4dVar == null || this.H <= 0) ? dgcVar.d.a : Math.max(this.G, dgcVar.d.a);
    }

    public final float d() {
        r4d r4dVar = this.E;
        dgc dgcVar = this.c;
        return (r4dVar == null || this.H <= 0) ? dgcVar.d.a : Math.max(this.G, dgcVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final gs5 f(int i) {
        t5d t5dVar = this.r;
        return t5dVar != null ? t5dVar.a.f(i) : gs5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        hm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + hm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            c6d c6dVar = this.y;
            hm.r(c6dVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                hm.d3(c6dVar, 1000L);
            }
        }
    }

    public final void j(t5d t5dVar) {
        k(t5dVar, this.r != null);
    }

    public final void k(t5d t5dVar, boolean z) {
        gs5 gs5Var;
        gs5 gs5Var2;
        int i;
        w94 w94Var;
        t5d b = b(t5dVar);
        this.r = b;
        if (b != null) {
            q5d q5dVar = b.a;
            gs5Var = gs5.a(q5dVar.f(647), q5dVar.g(647));
            gs5Var2 = q5dVar.f(8);
        } else {
            gs5Var = gs5.e;
            gs5Var2 = gs5Var;
        }
        vk4 vk4Var = this.f;
        oz5 oz5Var = (oz5) vk4Var.c;
        boolean z2 = gs5Var2.d > 0;
        oz5 oz5Var2 = !z ? z2 ? oz5.d : oz5.a : z2 ? oz5.c : oz5.b;
        if (oz5Var != oz5Var2) {
            vk4Var.a(oz5Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && gs5Var2.d > 0) {
            this.w = 0;
        }
        gs5 a = gs5.a(gs5Var2, gs5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        gs5 a2 = gs5.a(gs5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        w94 w94Var2 = this.a;
        dgc dgcVar = this.d;
        dgc dgcVar2 = this.c;
        cgc cgcVar = this.b;
        if (z) {
            if (cgcVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                w94Var = w94Var2;
            } else {
                w94Var = w94Var2;
                i = i7;
                if (!dgcVar2.b(i9, i8, i7, i6) && !dgcVar.b(i4, i3, i2, i5)) {
                    if (oz5Var != oz5Var2) {
                        runnable.run();
                    }
                }
            }
            w94Var.b();
            cgcVar.c(false);
            dgcVar2.c(false);
            dgcVar.c(false);
            cgcVar.c = i5 > 0 ? 1.0f : 0.0f;
            dgcVar2.e(i9, i8, i, i6);
            dgcVar.e(i4, i3, i2, i5);
            w94 w94Var3 = w94Var;
            w94Var3.c(0.0f);
            w94Var3.a(1.0f);
        } else {
            w94Var2.b();
            cgcVar.d(i5 > 0 ? 1.0f : 0.0f);
            dgcVar2.d(i9, i8, i7, i6);
            dgcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // q4d
    public final void o(t5d t5dVar) {
        t5d b = b(t5dVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // q4d
    public final void v() {
        this.H++;
    }

    public t5d b(t5d t5dVar) {
        return t5dVar;
    }
}
