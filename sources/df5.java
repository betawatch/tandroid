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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class df5 extends ki1 {
    public di1 A0;
    public float B0;
    public boolean C0;

    public df5(long j) {
        super(j);
        this.d = true;
    }

    @Override // ki1
    public final void B0() {
        eu euVar = new eu(this, getParentActivity(), this.resourceProvider, (byte) 23);
        this.N = euVar;
        euVar.setOnScrollListener(new tp2(this, (byte) 17));
        this.N.setSections(true);
    }

    @Override // ki1
    public final int D0() {
        return getMessagesController().l4.h2.f();
    }

    @Override // ki1
    public final int E0() {
        return 2131749187;
    }

    @Override // ki1
    public final int F0() {
        return 2131749189;
    }

    @Override // ki1
    public final int I0() {
        return 2131749185;
    }

    @Override // ki1
    public final int J0() {
        return getMessagesController().l4.l2.f();
    }

    @Override // ki1
    public final int K0() {
        return 2131749186;
    }

    @Override // ki1
    public final int L0() {
        return getMessagesController().l4.m2.f();
    }

    @Override // ki1
    public final int M0() {
        return 4;
    }

    @Override // ki1
    public final int N0() {
        return getMessagesController().l4.n2.f();
    }

    @Override // ki1
    public final int O0() {
        return 2131749150;
    }

    @Override // ki1
    public final int P0() {
        return 2131749144;
    }

    @Override // ki1
    public final int Q0() {
        return 2131749145;
    }

    @Override // ki1
    public final int R0() {
        return 2131749130;
    }

    @Override // ki1
    public final int S0() {
        return getMessagesController().l4.k2.f();
    }

    @Override // ki1
    public final int T0() {
        return 2131749131;
    }

    @Override // ki1
    public final boolean V0() {
        return ae2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override // ki1
    public final void a1(final int i) {
        if (this.c == null || this.C0) {
            return;
        }
        this.C0 = true;
        fg7.s1(this.currentAccount).G0().b(this.a, this.c, new vhc() { // from class: af5
            @Override // vhc
            public final void a(Object obj) {
                df5.this.o1(i, (kh1) obj);
            }
        });
    }

    @Override // ki1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        g1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new bf5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // ki1, kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == or7.T && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            i1();
        }
    }

    @Override // ki1
    public final void e1(boolean z) {
        super.e1(z);
        di1 di1Var = this.A0;
        if (di1Var != null) {
            TextView textView = di1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            textView.setText(gl.T2(ue6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // ki1
    public final void g1(boolean z) {
        super.g1(z);
        this.actionBar.setBackgroundColor(0);
        co2 co2Var = new co2(new ColorDrawable(etb.v0(etb.d6, this.resourceProvider)), etb.W0(getParentActivity(), R.drawable.greydivider_bottom, etb.b7), 0, 0);
        co2Var.x = true;
        this.P.setBackground(co2Var);
        this.N.setBackgroundColor(getThemedColor(etb.a7));
        di1 di1Var = this.A0;
        if (di1Var == null || z) {
            return;
        }
        di1Var.a.b(this.currentAccount, this.s, false);
        this.A0.b.b(this.s, false);
        this.A0.updateColors();
    }

    @Override // ki1
    public final void j1() {
        xh1 xh1Var;
        xh1 xh1Var2;
        this.a0 = 0;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.f0 >= 0;
            this.S = 5;
            this.f0 = 4;
            if (!z && (xh1Var = this.O) != null) {
                xh1Var.i(4);
                this.O.g(this.d0);
                this.N.z0(0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (xh1Var2 = this.O) != null) {
                xh1Var2.s(i);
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

    public final void o1(int i, kh1 kh1Var) {
        if (kh1Var == null || getParentActivity() == null) {
            this.C0 = false;
            return;
        }
        cf5 cf5Var = new cf5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        cf5Var.m1(kh1Var);
        cf5Var.l1(this.c, true);
        cf5Var.n1(this.a);
        cf5Var.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        di1 di1Var = this.A0;
        if (di1Var != null) {
            di1Var.a();
        }
    }

    @Override // ki1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.T);
        return super.onFragmentCreate();
    }

    @Override // ki1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.T);
    }

    @Override // ki1
    public final void z0() {
        y0();
        ub9 ub9Var = this.N;
        if (ub9Var != null) {
            ub9Var.setBackgroundColor(getThemedColor(etb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof co2)) {
            return;
        }
        Drawable drawable = ((co2) this.P.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(etb.v0(etb.d6, this.resourceProvider));
            this.P.invalidate();
        }
    }
}
