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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class dic extends e {
    public za a;
    public ja4 b;
    public int c;
    public int d;

    public dic() {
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
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Z(ArrayList arrayList, bic bicVar) {
        List<g85> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                x85 x85Var = D.c;
                if (x85Var != null) {
                }
            }
            arrayList.add(sgc.v(kh6.M0(2131742598, null)));
            sgc e = sgc.e(1, kh6.M0(2131742600, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(sgc.D(kh6.M0(2131742595, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        x85 x85Var2 = D.c;
                        if (x85Var2 != null) {
                        }
                    }
                }
                sgc e2 = sgc.e(4, kh6.M0(2131742724, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (g85 g85Var : list) {
                        if (g85Var.e) {
                            boolean z2 = o21.a;
                        } else {
                            if (z) {
                                arrayList.add(sgc.D(null));
                                arrayList.add(sgc.v(kh6.M0(2131742613, null)));
                                z = false;
                            }
                            String str = g85Var.a;
                            long j = g85Var.c;
                            int i = g85Var.b;
                            boolean z3 = g85Var.e;
                            int i2 = a2d.b;
                            sgc L = sgc.L(a2d.class);
                            L.m = str;
                            L.C = j;
                            L.A = i;
                            L.r = z3;
                            arrayList.add(L);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(sgc.D(kh6.M0(2131742612, null)));
                    return;
                }
                return;
            }
            arrayList.add(sgc.v(kh6.M0(2131742710, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                sgc e3 = sgc.e(3, kh6.M0(2131742719, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(sgc.D(kh6.M0(2131742771, null)));
            } else {
                sgc e4 = sgc.e(2, kh6.M0(2131742711, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(sgc.D(kh6.M0(2131742774, null)));
            }
            sgc e22 = sgc.e(4, kh6.M0(2131742724, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence a0() {
        return kh6.M0(2131752699, null);
    }

    public void b0(sgc sgcVar, View view) {
        byte b = 1;
        if (sgcVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, b));
            return;
        }
        if (sgcVar.a == 29) {
            Object obj = sgcVar.H;
            if (obj instanceof v51) {
                Bundle j = j07.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new kw1(j));
            }
        }
    }

    public boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        vv8 vv8Var = new vv8(this, (byte) 24);
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setBackButtonDrawable(new oe0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(vv8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new oe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(vv8Var);
        }
        this.b = new ja4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            lxb.h(nwb.a7, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (zkc) new u7b(this, (byte) 11), (elc) new cic(this), (flc) new cic(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, k1f.c(-1.0f, -1));
        ja4 ja4Var = this.b;
        this.fragmentView = ja4Var;
        return ja4Var;
    }
}
