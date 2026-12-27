// default package

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class av6 extends e {
    public ma2 a;
    public oo9 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.j7));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131748380, null));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 6));
        this.a = new ma2(this, context, (byte) 6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xh6(1, false));
        frameLayout.addView(this.b, tzg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new zu6(this));
        this.b.z1();
        this.b.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        Integer num = null;
        if (i == this.c) {
            int i2 = 0;
            for (int i3 = 3; i3 >= 0; i3--) {
                if (!mfe.h(i3).o()) {
                    i2++;
                    if (num == null) {
                        num = Integer.valueOf(i3);
                    }
                }
            }
            if (!mfe.n()) {
                i2--;
            }
            if (i2 > 0 && num != null) {
                presentFragment(new xu6(num.intValue()));
                return;
            } else {
                if (mfe.n()) {
                    return;
                }
                showDialog(new kh6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (i == this.d) {
            presentFragment(PasscodeActivity.v0());
            return;
        }
        if (i == this.e) {
            presentFragment(new x91());
            return;
        }
        if (i == this.f) {
            presentFragment(new x8(3));
            return;
        }
        if (i == this.h) {
            showDialog(dl.R(this, null));
            return;
        }
        if (i != this.r || getParentActivity() == null) {
            return;
        }
        df dfVar = new df(3, null, getParentActivity());
        dfVar.r(500L);
        int i4 = this.currentAccount;
        dt6 dt6Var = new dt6(this, dfVar, (byte) 9);
        c[] cVarArr = c.U;
        if (kq7.w1(i4).r4.D0.f) {
            an.h3(new f53(i4, dt6Var, (byte) 12));
        } else {
            dt6Var.run();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r10.f() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(df dfVar) {
        long j;
        dfVar.dismiss();
        if (kq7.w1(this.currentAccount).r4.D0.f) {
            c F = c.F(this.currentAccount);
            df5 e = df5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d = e.d();
            j = e.f() + (d == null ? 0L : Math.max(0L, d.pending_ton));
            if (j > 0) {
                TL_wallet.WalletState walletState = F.e;
                if (!(!(walletState instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState).backup_enabled)) {
                }
            }
            j = 0;
            for (qe5 qe5Var : F.L) {
                if (!qe5Var.e && !qe5Var.d) {
                    long j2 = qe5Var.c;
                    if (j2 > 0) {
                        j += j2;
                    }
                }
            }
        } else {
            j = 0;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.V = qo6.M0(2131748382, null);
        alertDialog$Builder.a.X = an.X2(j > 0 ? qo6.a0(null, null, 2131754034, c.z(c.v(j, false))) : qo6.M0(2131754035, null));
        alertDialog$Builder.j(qo6.M0(2131748382, null), new zu6(this));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        kq7.w1(this.currentAccount).Q3(1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        cx3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        this.w = 1;
        if (mfe.c() < 4) {
            int i = this.w;
            this.w = i + 1;
            this.c = i;
        } else {
            this.c = -1;
        }
        if (pxa.q.length() <= 0) {
            int i2 = this.w;
            this.w = i2 + 1;
            this.d = i2;
        } else {
            this.d = -1;
        }
        int i3 = this.w;
        this.e = i3;
        this.f = i3 + 1;
        this.h = i3 + 2;
        this.n = i3 + 3;
        this.r = i3 + 4;
        this.w = i3 + 6;
        this.s = i3 + 5;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.a;
        if (ma2Var != null) {
            ma2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
