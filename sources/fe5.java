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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fe5 extends yh1 {
    public rh1 A0;
    public float B0;
    public boolean C0;

    public fe5(long j) {
        super(j);
        this.d = true;
    }

    @Override // yh1
    public final void A0() {
        fu fuVar = new fu(this, getParentActivity(), this.resourceProvider, (byte) 23);
        this.N = fuVar;
        fuVar.setOnScrollListener(new dp2(this, (byte) 16));
        this.N.setSections(true);
    }

    @Override // yh1
    public final int C0() {
        return getMessagesController().l4.h2.f();
    }

    @Override // yh1
    public final int D0() {
        return 2131749187;
    }

    @Override // yh1
    public final int E0() {
        return 2131749189;
    }

    @Override // yh1
    public final int H0() {
        return 2131749185;
    }

    @Override // yh1
    public final int I0() {
        return getMessagesController().l4.l2.f();
    }

    @Override // yh1
    public final int J0() {
        return 2131749186;
    }

    @Override // yh1
    public final int K0() {
        return getMessagesController().l4.m2.f();
    }

    @Override // yh1
    public final int L0() {
        return 4;
    }

    @Override // yh1
    public final int M0() {
        return getMessagesController().l4.n2.f();
    }

    @Override // yh1
    public final int N0() {
        return 2131749150;
    }

    @Override // yh1
    public final int O0() {
        return 2131749144;
    }

    @Override // yh1
    public final int P0() {
        return 2131749145;
    }

    @Override // yh1
    public final int Q0() {
        return 2131749130;
    }

    @Override // yh1
    public final int R0() {
        return getMessagesController().l4.k2.f();
    }

    @Override // yh1
    public final int S0() {
        return 2131749131;
    }

    @Override // yh1
    public final boolean U0() {
        return gd2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override // yh1
    public final void Z0(final int i) {
        if (this.c == null || this.C0) {
            return;
        }
        this.C0 = true;
        ef7.s1(this.currentAccount).G0().b(this.a, this.c, new ngc() { // from class: ce5
            @Override // ngc
            public final void a(Object obj) {
                fe5.this.n1(i, (yg1) obj);
            }
        });
    }

    @Override // yh1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        f1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new de5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // yh1
    public final void d1(boolean z) {
        super.d1(z);
        rh1 rh1Var = this.A0;
        if (rh1Var != null) {
            TextView textView = rh1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            textView.setText(hl.T2(xd6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // yh1, hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == lq7.T && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            h1();
        }
    }

    @Override // yh1
    public final void f1(boolean z) {
        super.f1(z);
        this.actionBar.setBackgroundColor(0);
        jn2 jn2Var = new jn2(new ColorDrawable(xrb.v0(xrb.d6, this.resourceProvider)), xrb.W0(getParentActivity(), R.drawable.greydivider_bottom, xrb.b7), 0, 0);
        jn2Var.x = true;
        this.P.setBackground(jn2Var);
        this.N.setBackgroundColor(getThemedColor(xrb.a7));
        rh1 rh1Var = this.A0;
        if (rh1Var == null || z) {
            return;
        }
        rh1Var.a.b(this.currentAccount, this.s, false);
        this.A0.b.b(this.s, false);
        this.A0.updateColors();
    }

    @Override // yh1
    public final void i1() {
        lh1 lh1Var;
        lh1 lh1Var2;
        this.a0 = 0;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.f0 >= 0;
            this.S = 5;
            this.f0 = 4;
            if (!z && (lh1Var = this.O) != null) {
                lh1Var.i(4);
                this.O.g(this.d0);
                this.N.y0(0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (lh1Var2 = this.O) != null) {
                lh1Var2.s(i);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.i0 = i2 + 1;
        this.j0 = i2 + 2;
        this.g0 = i2 + 3;
        this.S = i2 + 5;
        this.h0 = i2 + 4;
        TLRPC.ChatFull N0 = getMessagesController().N0(-this.a);
        if (N0 == null || !N0.can_set_stickers) {
            this.k0 = -1;
            this.l0 = -1;
        } else {
            int i3 = this.S;
            this.k0 = i3;
            this.S = i3 + 2;
            this.l0 = i3 + 1;
        }
        int i4 = this.S;
        this.T = i4;
        this.X = i4 + 1;
        this.Y = i4 + 2;
        this.S = i4 + 4;
        this.Z = i4 + 3;
    }

    public final void n1(int i, yg1 yg1Var) {
        if (yg1Var == null || getParentActivity() == null) {
            this.C0 = false;
            return;
        }
        ee5 ee5Var = new ee5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        ee5Var.s1(yg1Var);
        ee5Var.r1(this.c, true);
        ee5Var.t1(this.a);
        ee5Var.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rh1 rh1Var = this.A0;
        if (rh1Var != null) {
            rh1Var.a();
        }
    }

    @Override // yh1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.T);
        return super.onFragmentCreate();
    }

    @Override // yh1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.T);
    }

    @Override // yh1
    public final void y0() {
        x0();
        ra9 ra9Var = this.N;
        if (ra9Var != null) {
            ra9Var.setBackgroundColor(getThemedColor(xrb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof jn2)) {
            return;
        }
        Drawable drawable = ((jn2) this.P.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(xrb.v0(xrb.d6, this.resourceProvider));
            this.P.invalidate();
        }
    }
}
