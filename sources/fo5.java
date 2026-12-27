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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fo5 extends tk1 {
    public mk1 D0;
    public float E0;
    public boolean F0;

    public fo5(long j) {
        super(j);
        this.d = true;
    }

    @Override // tk1
    public final void H0() {
        G0();
        pn9 pn9Var = this.Q;
        if (pn9Var != null) {
            pn9Var.setBackgroundColor(getThemedColor(fqd.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof jr2)) {
            return;
        }
        Drawable drawable = ((jr2) this.S.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(fqd.u0(fqd.X5, this.resourceProvider));
            this.S.invalidate();
        }
    }

    @Override // tk1
    public final void J0() {
        cw cwVar = new cw(this, getParentActivity(), this.resourceProvider, (byte) 24);
        this.Q = cwVar;
        cwVar.setOnScrollListener(new ss2(this, (byte) 19));
        this.Q.setSections(true);
    }

    @Override // tk1
    public final int L0() {
        return getMessagesController().r4.o2.f();
    }

    @Override // tk1
    public final int M0() {
        return 2131749083;
    }

    @Override // tk1
    public final int N0() {
        return 2131749085;
    }

    @Override // tk1
    public final int Q0() {
        return 2131749081;
    }

    @Override // tk1
    public final int R0() {
        return getMessagesController().r4.s2.f();
    }

    @Override // tk1
    public final int S0() {
        return 2131749082;
    }

    @Override // tk1
    public final int T0() {
        return getMessagesController().r4.t2.f();
    }

    @Override // tk1
    public final int U0() {
        return 4;
    }

    @Override // tk1
    public final int V0() {
        return getMessagesController().r4.u2.f();
    }

    @Override // tk1
    public final int W0() {
        return 2131749046;
    }

    @Override // tk1
    public final int X0() {
        return 2131749040;
    }

    @Override // tk1
    public final int Y0() {
        return 2131749041;
    }

    @Override // tk1
    public final int Z0() {
        return 2131749026;
    }

    @Override // tk1
    public final int a1() {
        return getMessagesController().r4.r2.f();
    }

    @Override // tk1
    public final int b1() {
        return 2131749027;
    }

    @Override // tk1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        o1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new do5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // tk1
    public final boolean d1() {
        return xg2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override // tk1, m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == q28.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override // tk1
    public final void i1(final int i) {
        if (this.c == null || this.F0) {
            return;
        }
        this.F0 = true;
        wp7.w1(this.currentAccount).I0().b(this.a, this.c, new ege() { // from class: co5
            @Override // ege
            public final void a(Object obj) {
                fo5.this.w1(i, (tj1) obj);
            }
        });
    }

    @Override // tk1
    public final void m1(boolean z) {
        super.m1(z);
        mk1 mk1Var = this.D0;
        if (mk1Var != null) {
            TextView textView = mk1Var.d;
            goc gocVar = this.c;
            textView.setText(an.X2(oo6.G(gocVar != null ? gocVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // tk1
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        jr2 jr2Var = new jr2(new ColorDrawable(fqd.u0(fqd.X5, this.resourceProvider)), fqd.Y0(getParentActivity(), R.drawable.greydivider_bottom, fqd.V6), 0, 0);
        jr2Var.x = true;
        this.S.setBackground(jr2Var);
        this.Q.setBackgroundColor(getThemedColor(fqd.U6));
        mk1 mk1Var = this.D0;
        if (mk1Var == null || z) {
            return;
        }
        mk1Var.a.b(this.currentAccount, this.s, false);
        this.D0.b.b(this.s, false);
        this.D0.updateColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        mk1 mk1Var = this.D0;
        if (mk1Var != null) {
            mk1Var.a();
        }
    }

    @Override // tk1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.V);
        return super.onFragmentCreate();
    }

    @Override // tk1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.V);
    }

    @Override // tk1
    public final void r1() {
        gk1 gk1Var;
        gk1 gk1Var2;
        this.d0 = 0;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.i0 >= 0;
            this.V = 5;
            this.i0 = 4;
            if (!z && (gk1Var = this.R) != null) {
                gk1Var.i(4);
                this.R.g(this.g0);
                this.Q.B0(0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (gk1Var2 = this.R) != null) {
                gk1Var2.s(i);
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

    public final void w1(int i, tj1 tj1Var) {
        if (tj1Var == null || getParentActivity() == null) {
            this.F0 = false;
            return;
        }
        eo5 eo5Var = new eo5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        eo5Var.n1(tj1Var);
        eo5Var.m1(this.c, true);
        eo5Var.o1(this.a);
        eo5Var.show();
    }
}
