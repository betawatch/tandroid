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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hv6 extends e {
    public ta2 a;
    public uo9 b;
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
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.j7));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xo6.M0(2131748377, null));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 6));
        this.a = new ta2(this, context, (byte) 6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new di6(1, false));
        frameLayout.addView(this.b, mgf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new gv6(this));
        this.b.z1();
        this.b.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    public final void g0(int i) {
        Integer num = null;
        if (i == this.c) {
            int i2 = 0;
            for (int i3 = 3; i3 >= 0; i3--) {
                if (!hwc.h(i3).o()) {
                    i2++;
                    if (num == null) {
                        num = Integer.valueOf(i3);
                    }
                }
            }
            if (!hwc.n()) {
                i2--;
            }
            if (i2 > 0 && num != null) {
                presentFragment(new ev6(num.intValue()));
                return;
            } else {
                if (hwc.n()) {
                    return;
                }
                showDialog(new rh6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (i == this.d) {
            presentFragment(PasscodeActivity.u0());
            return;
        }
        if (i == this.e) {
            presentFragment(new da1());
            return;
        }
        if (i == this.f) {
            presentFragment(new x8(3));
            return;
        }
        if (i == this.h) {
            showDialog(el.R(this, null));
            return;
        }
        if (i != this.r || getParentActivity() == null) {
            return;
        }
        ef efVar = new ef(3, null, getParentActivity());
        efVar.r(500L);
        int i4 = this.currentAccount;
        kt6 kt6Var = new kt6(this, efVar, (byte) 9);
        c[] cVarArr = c.U;
        if (pq7.v1(i4).r4.B0.f) {
            cn.g3(new n53(i4, kt6Var, (byte) 12));
        } else {
            kt6Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r10.f() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(ef efVar) {
        long j;
        efVar.dismiss();
        if (pq7.v1(this.currentAccount).r4.B0.f) {
            c F = c.F(this.currentAccount);
            lf5 e = lf5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d = e.d();
            j = e.f() + (d == null ? 0L : Math.max(0L, d.pending_ton));
            if (j > 0) {
                TL_wallet.WalletState walletState = F.e;
                if (!(!(walletState instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState).backup_enabled)) {
                }
            }
            j = 0;
            for (xe5 xe5Var : F.L) {
                if (!xe5Var.e && !xe5Var.d) {
                    long j2 = xe5Var.c;
                    if (j2 > 0) {
                        j += j2;
                    }
                }
            }
        } else {
            j = 0;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.V = xo6.M0(2131748379, null);
        alertDialog$Builder.a.X = cn.W2(j > 0 ? xo6.a0(null, null, 2131754034, c.z(c.v(j, false))) : xo6.M0(2131754035, null));
        alertDialog$Builder.j(xo6.M0(2131748379, null), new gv6(this));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final /* synthetic */ void i0() {
        pq7.v1(this.currentAccount).O3(1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ix3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        this.w = 1;
        if (hwc.c() < 4) {
            int i = this.w;
            this.w = i + 1;
            this.c = i;
        } else {
            this.c = -1;
        }
        if (yxa.q.length() <= 0) {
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
        ta2 ta2Var = this.a;
        if (ta2Var != null) {
            ta2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
