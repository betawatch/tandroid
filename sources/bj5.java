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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bj5 extends fj1 {
    public yi1 A0;
    public float B0;
    public boolean C0;

    public bj5(long j) {
        super(j);
        this.d = true;
    }

    @Override // fj1
    public final void A0() {
        z0();
        bi9 bi9Var = this.N;
        if (bi9Var != null) {
            bi9Var.setBackgroundColor(getThemedColor(p0c.U6));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof jp2)) {
            return;
        }
        Drawable drawable = ((jp2) this.P.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(p0c.u0(p0c.X5, this.resourceProvider));
            this.P.invalidate();
        }
    }

    @Override // fj1
    public final void C0() {
        cv cvVar = new cv(this, getParentActivity(), this.resourceProvider, (byte) 24);
        this.N = cvVar;
        cvVar.setOnScrollListener(new zq2(this, (byte) 18));
        this.N.setSections(true);
    }

    @Override // fj1
    public final int E0() {
        return getMessagesController().n4.n2.f();
    }

    @Override // fj1
    public final int F0() {
        return 2131749113;
    }

    @Override // fj1
    public final int G0() {
        return 2131749115;
    }

    @Override // fj1
    public final int J0() {
        return 2131749111;
    }

    @Override // fj1
    public final int K0() {
        return getMessagesController().n4.r2.f();
    }

    @Override // fj1
    public final int L0() {
        return 2131749112;
    }

    @Override // fj1
    public final int M0() {
        return getMessagesController().n4.s2.f();
    }

    @Override // fj1
    public final int N0() {
        return 4;
    }

    @Override // fj1
    public final int O0() {
        return getMessagesController().n4.t2.f();
    }

    @Override // fj1
    public final int P0() {
        return 2131749076;
    }

    @Override // fj1
    public final int Q0() {
        return 2131749070;
    }

    @Override // fj1
    public final int R0() {
        return 2131749071;
    }

    @Override // fj1
    public final int S0() {
        return 2131749056;
    }

    @Override // fj1
    public final int T0() {
        return getMessagesController().n4.q2.f();
    }

    @Override // fj1
    public final int U0() {
        return 2131749057;
    }

    @Override // fj1
    public final boolean W0() {
        return bf2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override // fj1
    public final void b1(final int i) {
        if (this.c == null || this.C0) {
            return;
        }
        this.C0 = true;
        pk7.u1(this.currentAccount).G0().b(this.a, this.c, new cqc() { // from class: yi5
            @Override // cqc
            public final void a(Object obj) {
                bj5.this.p1(i, (fi1) obj);
            }
        });
    }

    @Override // fj1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        h1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new zi5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // fj1, tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == xw7.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            j1();
        }
    }

    @Override // fj1
    public final void f1(boolean z) {
        super.f1(z);
        yi1 yi1Var = this.A0;
        if (yi1Var != null) {
            TextView textView = yi1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            textView.setText(bm.W2(wi6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // fj1
    public final void h1(boolean z) {
        super.h1(z);
        this.actionBar.setBackgroundColor(0);
        jp2 jp2Var = new jp2(new ColorDrawable(p0c.u0(p0c.X5, this.resourceProvider)), p0c.X0(getParentActivity(), R.drawable.greydivider_bottom, p0c.V6), 0, 0);
        jp2Var.x = true;
        this.P.setBackground(jp2Var);
        this.N.setBackgroundColor(getThemedColor(p0c.U6));
        yi1 yi1Var = this.A0;
        if (yi1Var == null || z) {
            return;
        }
        yi1Var.a.b(this.currentAccount, this.s, false);
        this.A0.b.b(this.s, false);
        this.A0.updateColors();
    }

    @Override // fj1
    public final void k1() {
        si1 si1Var;
        si1 si1Var2;
        this.a0 = 0;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.f0 >= 0;
            this.S = 5;
            this.f0 = 4;
            if (!z && (si1Var = this.O) != null) {
                si1Var.i(4);
                this.O.g(this.d0);
                this.N.B0(0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (si1Var2 = this.O) != null) {
                si1Var2.s(i);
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

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        yi1 yi1Var = this.A0;
        if (yi1Var != null) {
            yi1Var.a();
        }
    }

    @Override // fj1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.V);
        return super.onFragmentCreate();
    }

    @Override // fj1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.V);
    }

    public final void p1(int i, fi1 fi1Var) {
        if (fi1Var == null || getParentActivity() == null) {
            this.C0 = false;
            return;
        }
        aj5 aj5Var = new aj5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        aj5Var.n1(fi1Var);
        aj5Var.m1(this.c, true);
        aj5Var.o1(this.a);
        aj5Var.show();
    }
}
