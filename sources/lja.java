// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lja extends e11 implements m28 {
    public final int R1;
    public final kfb S1;
    public final HashSet T1;
    public final ve4 U1;
    public final FrameLayout V1;
    public final y71 W1;
    public w66 X1;
    public final ab5 Y1;
    public final ab5 Z1;
    public kce a2;
    public r26 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lja(e eVar, long j, int i, e91 e91Var) {
        super(r3, eVar, new d11(r4));
        Activity parentActivity = eVar.getParentActivity();
        d11 d11Var = new d11();
        d11Var.f = 2;
        d11Var.b = 3;
        d11Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = r26.e;
        Context context = getContext();
        ab5 ab5Var = new ab5();
        this.Y1 = ab5Var;
        ab5Var.a(fqd.u0(fqd.X5, this.K0));
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        ab5 ab5Var2 = new ab5();
        this.Z1 = ab5Var2;
        int i2 = fqd.U6;
        ab5Var2.a(fqd.u0(i2, this.K0));
        go0 go0Var2 = new go0(ab5Var2, ab5Var2, ab5Var2);
        this.E1 = false;
        this.D1 = an.M(12.0f);
        p0(fqd.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new kfb(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new kja(this, this.n1.y().a(1, R.drawable.ic_ab_other), j));
        y71 y71Var = new y71(this.K0, getContext(), true);
        this.W1 = y71Var;
        y71Var.i(oo6.M0(2131750128, null), false, true);
        y71Var.setEnabled(false);
        y71Var.setStateListAnimator(null);
        y71Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(y71Var, hyg.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new o59(this, e91Var, (byte) 10));
        eo0 c = go0Var.c(frameLayout2, null, false);
        c.q(d0g.j(this.K0));
        c.s(an.M(28.0f));
        c.r(an.M(5.0f));
        frameLayout2.setBackground(c);
        y4h.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, hyg.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        no0 no0Var = new no0(go0Var2.c(frameLayout, null, false));
        no0Var.b(an.M(40.0f), true);
        no0Var.K = q28.w3;
        frameLayout.setBackground(no0Var);
        this.b.addView(frameLayout, hyg.e(-1, -2, 80));
        getContext();
        ve4 ve4Var = new ve4(3, false);
        this.U1 = ve4Var;
        ve4Var.O = new rt0(this, (byte) 16);
        this.m1.setPadding(an.M(9.0f) + this.v0, 0, an.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(ve4Var);
        this.m1.setOnItemClickListener(new if9(this, (byte) 7));
        this.m1.l(new nj7(this, (byte) 21));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        this.a2.O(true);
        q28.f(this.a).b(this, q28.M3);
        U0();
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, false, new hy8(this, (byte) 20), this.K0);
        this.a2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(an.M(9.0f) + this.b2.a + this.v0, 0, an.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        r26 r26Var = this.b2;
        int i = r26Var.a;
        int i2 = this.v0;
        int i3 = r26Var.c + i2;
        int i4 = r26Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // d01
    public final h8f V(h8f h8fVar) {
        this.b2 = an.J0(h8fVar, false);
        U0();
        return h8f.b;
    }

    public final boolean V0() {
        pn9 pn9Var = this.m1;
        if (pn9Var != null && pn9Var.K) {
            for (int i = 0; i < pn9Var.getChildCount(); i++) {
                if (pn9Var.getChildAt(i) instanceof ht4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if (i != q28.M3 || (kceVar = this.a2) == null) {
            return;
        }
        kceVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        q28.f(this.a).n(this, q28.M3);
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            ab5 ab5Var = this.Y1;
            if (ab5Var != null) {
                ab5Var.a(fqd.u0(fqd.X5, this.K0));
            }
            ab5 ab5Var2 = this.Z1;
            if (ab5Var2 != null) {
                ab5Var2.a(fqd.u0(fqd.U6, this.K0));
            }
            int u0 = fqd.u0(fqd.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
