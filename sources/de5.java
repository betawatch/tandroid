// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class de5 extends mi1 {
    public gi1 D0;
    public float E0;
    public boolean F0;

    public de5(long j) {
        super(j);
        this.d = true;
    }

    @Override // mi1
    public final void H0() {
        G0();
        a89 a89Var = this.Q;
        if (a89Var != null) {
            a89Var.setBackgroundColor(getThemedColor(eve.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof mm2)) {
            return;
        }
        Drawable drawable = ((mm2) this.S.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(eve.u0(eve.X5, this.resourceProvider));
            this.S.invalidate();
        }
    }

    @Override // mi1
    public final void J0() {
        pv pvVar = new pv(this, getParentActivity(), this.resourceProvider, (byte) 25);
        this.Q = pvVar;
        pvVar.setOnScrollListener(new un2(this, (byte) 20));
        this.Q.setSections(true);
    }

    @Override // mi1
    public final int L0() {
        return getMessagesController().r4.q2.f();
    }

    @Override // mi1
    public final int M0() {
        return 2131749083;
    }

    @Override // mi1
    public final int N0() {
        return 2131749085;
    }

    @Override // mi1
    public final int Q0() {
        return 2131749081;
    }

    @Override // mi1
    public final int R0() {
        return getMessagesController().r4.u2.f();
    }

    @Override // mi1
    public final int S0() {
        return 2131749082;
    }

    @Override // mi1
    public final int T0() {
        return getMessagesController().r4.v2.f();
    }

    @Override // mi1
    public final int U0() {
        return 4;
    }

    @Override // mi1
    public final int V0() {
        return getMessagesController().r4.w2.f();
    }

    @Override // mi1
    public final int W0() {
        return 2131749046;
    }

    @Override // mi1
    public final int X0() {
        return 2131749040;
    }

    @Override // mi1
    public final int Y0() {
        return 2131749041;
    }

    @Override // mi1
    public final int Z0() {
        return 2131749026;
    }

    @Override // mi1
    public final int a1() {
        return getMessagesController().r4.t2.f();
    }

    @Override // mi1
    public final int b1() {
        return 2131749027;
    }

    @Override // mi1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        o1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new be5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // mi1
    public final boolean d1() {
        return lc2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override // mi1, fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == jq7.V && ((nlb) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override // mi1
    public final void i1(final int i) {
        if (this.c == null || this.F0) {
            return;
        }
        this.F0 = true;
        rd7.w1(this.currentAccount).I0().W(this.a, this.c, new xjf() { // from class: ae5
            @Override // xjf
            public final void a(Object obj) {
                de5.this.w1(i, (ph1) obj);
            }
        });
    }

    @Override // mi1
    public final void m1(boolean z) {
        super.m1(z);
        gi1 gi1Var = this.D0;
        if (gi1Var != null) {
            TextView textView = gi1Var.d;
            usd usdVar = this.c;
            textView.setText(pm.X2(md6.G(usdVar != null ? usdVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // mi1
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        mm2 mm2Var = new mm2(new ColorDrawable(eve.u0(eve.X5, this.resourceProvider)), eve.Y0(getParentActivity(), R.drawable.greydivider_bottom, eve.V6), 0, 0);
        mm2Var.x = true;
        this.S.setBackground(mm2Var);
        this.Q.setBackgroundColor(getThemedColor(eve.U6));
        gi1 gi1Var = this.D0;
        if (gi1Var == null || z) {
            return;
        }
        gi1Var.a.b(this.currentAccount, this.s, false);
        this.D0.b.b(this.s, false);
        this.D0.updateColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gi1 gi1Var = this.D0;
        if (gi1Var != null) {
            gi1Var.a();
        }
    }

    @Override // mi1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.V);
        return super.onFragmentCreate();
    }

    @Override // mi1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.V);
    }

    @Override // mi1
    public final void r1() {
        xc xcVar;
        xc xcVar2;
        this.d0 = 0;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.i0 >= 0;
            this.V = 5;
            this.i0 = 4;
            if (!z && (xcVar = this.R) != null) {
                xcVar.i(4);
                this.R.g(this.g0);
                this.Q.B0(0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (xcVar2 = this.R) != null) {
                xcVar2.s(i);
                this.R.g(this.g0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.l0 = i2 + 1;
        this.m0 = i2 + 2;
        this.j0 = i2 + 3;
        this.V = i2 + 5;
        this.k0 = i2 + 4;
        nlb P0 = getMessagesController().P0(-this.a);
        if (P0 == null || !P0.can_set_stickers) {
            this.n0 = -1;
            this.o0 = -1;
        } else {
            int i3 = this.V;
            this.n0 = i3;
            this.V = i3 + 2;
            this.o0 = i3 + 1;
        }
        int i4 = this.V;
        this.W = i4;
        this.a0 = i4 + 1;
        this.b0 = i4 + 2;
        this.V = i4 + 4;
        this.c0 = i4 + 3;
    }

    public final void w1(int i, ph1 ph1Var) {
        if (ph1Var == null || getParentActivity() == null) {
            this.F0 = false;
            return;
        }
        ce5 ce5Var = new ce5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        ce5Var.n1(ph1Var);
        ce5Var.m1(this.c, true);
        ce5Var.o1(this.a);
        ce5Var.show();
    }
}
