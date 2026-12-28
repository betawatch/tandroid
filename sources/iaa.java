// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iaa extends d01 implements uv7 {
    public final int R1;
    public final f5b S1;
    public final HashSet T1;
    public final hb4 U1;
    public final FrameLayout V1;
    public final v61 W1;
    public g16 X1;
    public final z65 Y1;
    public final z65 Z1;
    public o4f a2;
    public dx5 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iaa(e eVar, long j, int i, a81 a81Var) {
        super(r3, eVar, new c01(r4));
        Activity parentActivity = eVar.getParentActivity();
        c01 c01Var = new c01();
        c01Var.f = 2;
        c01Var.b = 3;
        c01Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = dx5.e;
        Context context = getContext();
        z65 z65Var = new z65();
        this.Y1 = z65Var;
        z65Var.a(aje.u0(aje.X5, this.K0));
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        z65 z65Var2 = new z65();
        this.Z1 = z65Var2;
        int i2 = aje.U6;
        z65Var2.a(aje.u0(i2, this.K0));
        kn0 kn0Var2 = new kn0(z65Var2, z65Var2, z65Var2);
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        p0(aje.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new f5b(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new haa(this, this.n1.y().a(1, R.drawable.ic_ab_other), j));
        v61 v61Var = new v61(this.K0, getContext(), true);
        this.W1 = v61Var;
        v61Var.i(ki6.M0(2131750128, null), false, true);
        v61Var.setEnabled(false);
        v61Var.setStateListAnimator(null);
        v61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(v61Var, nqh.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new zx8(this, a81Var, (byte) 10));
        in0 c = kn0Var.c(frameLayout2, null, false);
        c.q(ksg.j(this.K0));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        frameLayout2.setBackground(c);
        cxh.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, nqh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(kn0Var2.c(frameLayout, null, false));
        rn0Var.b(nm.M(40.0f), true);
        rn0Var.K = yv7.w3;
        frameLayout.setBackground(rn0Var);
        this.b.addView(frameLayout, nqh.e(-1, -2, 80));
        getContext();
        hb4 hb4Var = new hb4(3, false);
        this.U1 = hb4Var;
        hb4Var.O = new ts0(this, (byte) 17);
        this.m1.setPadding(nm.M(9.0f) + this.v0, 0, nm.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(hb4Var);
        this.m1.setOnItemClickListener(new i79(this, (byte) 7));
        this.m1.l(new rc7(this, (byte) 23));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        this.a2.O(true);
        yv7.f(this.a).b(this, yv7.M3);
        U0();
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new xq8(this, (byte) 20), this.K0);
        this.a2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(nm.M(9.0f) + this.b2.a + this.v0, 0, nm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        dx5 dx5Var = this.b2;
        int i = dx5Var.a;
        int i2 = this.v0;
        int i3 = dx5Var.c + i2;
        int i4 = dx5Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // dz0
    public final g0g V(g0g g0gVar) {
        this.b2 = nm.J0(g0gVar, false);
        U0();
        return g0g.b;
    }

    public final boolean V0() {
        kf9 kf9Var = this.m1;
        if (kf9Var != null && kf9Var.K) {
            for (int i = 0; i < kf9Var.getChildCount(); i++) {
                if (kf9Var.getChildAt(i) instanceof kp4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if (i != yv7.M3 || (o4fVar = this.a2) == null) {
            return;
        }
        o4fVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        yv7.f(this.a).n(this, yv7.M3);
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            z65 z65Var = this.Y1;
            if (z65Var != null) {
                z65Var.a(aje.u0(aje.X5, this.K0));
            }
            z65 z65Var2 = this.Z1;
            if (z65Var2 != null) {
                z65Var2.a(aje.u0(aje.U6, this.K0));
            }
            int u0 = aje.u0(aje.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
