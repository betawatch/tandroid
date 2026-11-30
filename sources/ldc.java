// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ldc extends e {
    public wa a;
    public m84 b;
    public int c;
    public int d;

    public ldc() {
        super(null);
        this.c = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r0.f(r10.public_key) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0024, code lost:
    
        if (r8.f() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0.f(r10.public_key) == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Y(ArrayList arrayList, jdc jdcVar) {
        List<t45> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                l55 l55Var = D.c;
                if (l55Var != null) {
                }
            }
            arrayList.add(acc.u(xd6.M0(2131742657, null)));
            acc e = acc.e(1, xd6.M0(2131742659, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(acc.C(xd6.M0(2131742654, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        l55 l55Var2 = D.c;
                        if (l55Var2 != null) {
                        }
                    }
                }
                acc e2 = acc.e(4, xd6.M0(2131742783, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (t45 t45Var : list) {
                        if (t45Var.e) {
                            boolean z2 = g11.a;
                        } else {
                            if (z) {
                                arrayList.add(acc.C(null));
                                arrayList.add(acc.u(xd6.M0(2131742672, null)));
                                z = false;
                            }
                            String str = t45Var.a;
                            long j = t45Var.c;
                            int i = t45Var.b;
                            boolean z3 = t45Var.e;
                            int i2 = lxc.b;
                            acc K = acc.K(lxc.class);
                            K.m = str;
                            K.C = j;
                            K.A = i;
                            K.r = z3;
                            arrayList.add(K);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(acc.C(xd6.M0(2131742671, null)));
                    return;
                }
                return;
            }
            dp1.o(2131742769, null, arrayList);
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                acc e3 = acc.e(3, xd6.M0(2131742778, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(acc.C(xd6.M0(2131742830, null)));
            } else {
                acc e4 = acc.e(2, xd6.M0(2131742770, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(acc.C(xd6.M0(2131742833, null)));
            }
            acc e22 = acc.e(4, xd6.M0(2131742783, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence Z() {
        return xd6.M0(2131752698, null);
    }

    public void a0(acc accVar, View view) {
        byte b = 1;
        if (accVar.d == 1) {
            s41 d = s41.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new q41(d, b));
            return;
        }
        if (accVar.a == 29) {
            Object obj = accVar.H;
            if (obj instanceof n41) {
                Bundle j = uv6.j(6, "chatMode");
                j.putString("business_link", ((n41) obj).a.link);
                presentFragment(new cv1(j));
            }
        }
    }

    public boolean b0(acc accVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        fr8 fr8Var = new fr8(this, (byte) 25);
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.setBackButtonDrawable(new gd0(false));
            this.simpleActionBar.setTitle(Z());
            this.simpleActionBar.setActionBarMenuOnItemClick(fr8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new gd0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(Z());
            this.actionBar.setActionBarMenuOnItemClick(fr8Var);
        }
        this.b = new m84(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            vsb.h(xrb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new b8b(this, (byte) 10), new kdc(this), new kdc(this));
        this.a = waVar;
        this.b.addView(waVar, rwe.c(-1.0f, -1));
        m84 m84Var = this.b;
        this.fragmentView = m84Var;
        return m84Var;
    }
}
