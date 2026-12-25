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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mo5 extends yk1 {
    public rk1 D0;
    public float E0;
    public boolean F0;

    public mo5(long j) {
        super(j);
        this.d = true;
    }

    @Override // yk1
    public final void H0() {
        G0();
        un9 un9Var = this.Q;
        if (un9Var != null) {
            un9Var.setBackgroundColor(getThemedColor(d7c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof qr2)) {
            return;
        }
        Drawable drawable = ((qr2) this.S.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(d7c.u0(d7c.X5, this.resourceProvider));
            this.S.invalidate();
        }
    }

    @Override // yk1
    public final void J0() {
        ew ewVar = new ew(this, getParentActivity(), this.resourceProvider, (byte) 24);
        this.Q = ewVar;
        ewVar.setOnScrollListener(new zs2(this, (byte) 19));
        this.Q.setSections(true);
    }

    @Override // yk1
    public final int L0() {
        return getMessagesController().r4.n2.f();
    }

    @Override // yk1
    public final int M0() {
        return 2131749083;
    }

    @Override // yk1
    public final int N0() {
        return 2131749085;
    }

    @Override // yk1
    public final int Q0() {
        return 2131749081;
    }

    @Override // yk1
    public final int R0() {
        return getMessagesController().r4.r2.f();
    }

    @Override // yk1
    public final int S0() {
        return 2131749082;
    }

    @Override // yk1
    public final int T0() {
        return getMessagesController().r4.s2.f();
    }

    @Override // yk1
    public final int U0() {
        return 4;
    }

    @Override // yk1
    public final int V0() {
        return getMessagesController().r4.t2.f();
    }

    @Override // yk1
    public final int W0() {
        return 2131749046;
    }

    @Override // yk1
    public final int X0() {
        return 2131749040;
    }

    @Override // yk1
    public final int Y0() {
        return 2131749041;
    }

    @Override // yk1
    public final int Z0() {
        return 2131749026;
    }

    @Override // yk1
    public final int a1() {
        return getMessagesController().r4.q2.f();
    }

    @Override // yk1
    public final int b1() {
        return 2131749027;
    }

    @Override // yk1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        o1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new ko5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // yk1
    public final boolean d1() {
        return fh2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override // yk1, r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == v28.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override // yk1
    public final void i1(final int i) {
        if (this.c == null || this.F0) {
            return;
        }
        this.F0 = true;
        cq7.w1(this.currentAccount).I0().b(this.a, this.c, new cxc() { // from class: jo5
            @Override // cxc
            public final void a(Object obj) {
                mo5.this.w1(i, (yj1) obj);
            }
        });
    }

    @Override // yk1
    public final void m1(boolean z) {
        super.m1(z);
        rk1 rk1Var = this.D0;
        if (rk1Var != null) {
            TextView textView = rk1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            textView.setText(cn.W2(uo6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // yk1
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        qr2 qr2Var = new qr2(new ColorDrawable(d7c.u0(d7c.X5, this.resourceProvider)), d7c.Y0(getParentActivity(), R.drawable.greydivider_bottom, d7c.V6), 0, 0);
        qr2Var.x = true;
        this.S.setBackground(qr2Var);
        this.Q.setBackgroundColor(getThemedColor(d7c.U6));
        rk1 rk1Var = this.D0;
        if (rk1Var == null || z) {
            return;
        }
        rk1Var.a.b(this.currentAccount, this.s, false);
        this.D0.b.b(this.s, false);
        this.D0.updateColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rk1 rk1Var = this.D0;
        if (rk1Var != null) {
            rk1Var.a();
        }
    }

    @Override // yk1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.V);
        return super.onFragmentCreate();
    }

    @Override // yk1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.V);
    }

    @Override // yk1
    public final void r1() {
        lk1 lk1Var;
        lk1 lk1Var2;
        this.d0 = 0;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.i0 >= 0;
            this.V = 5;
            this.i0 = 4;
            if (!z && (lk1Var = this.R) != null) {
                lk1Var.i(4);
                this.R.g(this.g0);
                this.Q.B0(0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (lk1Var2 = this.R) != null) {
                lk1Var2.s(i);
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
        TLRPC.ChatFull P0 = getMessagesController().P0(-this.a);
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

    public final void w1(int i, yj1 yj1Var) {
        if (yj1Var == null || getParentActivity() == null) {
            this.F0 = false;
            return;
        }
        lo5 lo5Var = new lo5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        lo5Var.n1(yj1Var);
        lo5Var.m1(this.c, true);
        lo5Var.o1(this.a);
        lo5Var.show();
    }
}
