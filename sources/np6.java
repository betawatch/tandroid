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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class np6 extends e {
    public n82 a;
    public ch9 b;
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
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131748347, null));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 6));
        this.a = new n82(this, context, (byte) 10);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xb6(1, false));
        frameLayout.addView(this.b, euh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new mp6(this));
        this.b.z1();
        this.b.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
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
                if (!t9f.h(i3).o()) {
                    i2++;
                    if (num == null) {
                        num = Integer.valueOf(i3);
                    }
                }
            }
            if (!t9f.n()) {
                i2--;
            }
            if (i2 > 0 && num != null) {
                presentFragment(new kp6(num.intValue()));
                return;
            } else {
                if (t9f.n()) {
                    return;
                }
                showDialog(new kb6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (i == this.d) {
            presentFragment(PasscodeActivity.v0());
            return;
        }
        if (i == this.e) {
            presentFragment(new t81());
            return;
        }
        if (i == this.f) {
            presentFragment(new v8(3));
            return;
        }
        if (i == this.h) {
            showDialog(qk.R(this, null));
            return;
        }
        if (i != this.r || getParentActivity() == null) {
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.r(500L);
        int i4 = this.currentAccount;
        dn6 dn6Var = new dn6(this, zeVar, (byte) 11);
        c[] cVarArr = c.U;
        if (mk7.w1(i4).r4.D0.f) {
            nm.h3(new l23(i4, dn6Var, (byte) 12));
        } else {
            dn6Var.run();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r10.f() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(ze zeVar) {
        long j;
        zeVar.dismiss();
        if (mk7.w1(this.currentAccount).r4.D0.f) {
            c F = c.F(this.currentAccount);
            bb5 e = bb5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d = e.d();
            j = e.f() + (d == null ? 0L : Math.max(0L, d.pending_ton));
            if (j > 0) {
                u4d u4dVar = F.e;
                if (!(!(u4dVar instanceof v4d) ? false : ((v4d) u4dVar).backup_enabled)) {
                }
            }
            j = 0;
            for (oa5 oa5Var : F.L) {
                if (!oa5Var.e && !oa5Var.d) {
                    long j2 = oa5Var.c;
                    if (j2 > 0) {
                        j += j2;
                    }
                }
            }
        } else {
            j = 0;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.V = fj6.M0(2131748349, null);
        alertDialog$Builder.a.X = nm.X2(j > 0 ? fj6.a0(null, null, 2131754034, c.z(c.v(j, false))) : fj6.M0(2131754035, null));
        alertDialog$Builder.j(fj6.M0(2131748349, null), new mp6(this));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        mk7.w1(this.currentAccount).O3(1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        bu3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        this.w = 1;
        if (t9f.c() < 4) {
            int i = this.w;
            this.w = i + 1;
            this.c = i;
        } else {
            this.c = -1;
        }
        if (apa.q.length() <= 0) {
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
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
