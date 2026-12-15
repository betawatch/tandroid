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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class mjc extends e {
    public za a;
    public wa4 b;
    public int c;
    public int d;

    public mjc() {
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
    public void a0(ArrayList arrayList, kjc kjcVar) {
        List<v85> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                n95 n95Var = D.c;
                if (n95Var != null) {
                }
            }
            arrayList.add(zhc.v(fi6.M0(2131742567, null)));
            zhc e = zhc.e(1, fi6.M0(2131742569, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(zhc.E(fi6.M0(2131742564, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        n95 n95Var2 = D.c;
                        if (n95Var2 != null) {
                        }
                    }
                }
                zhc e2 = zhc.e(4, fi6.M0(2131742693, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.L;
                if (list.isEmpty()) {
                    for (v85 v85Var : list) {
                        if (v85Var.e) {
                            boolean z2 = o21.a;
                        } else {
                            if (z) {
                                arrayList.add(zhc.E(null));
                                arrayList.add(zhc.v(fi6.M0(2131742582, null)));
                                z = false;
                            }
                            String str = v85Var.a;
                            long j = v85Var.c;
                            int i = v85Var.b;
                            boolean z3 = v85Var.e;
                            int i2 = l3d.b;
                            zhc M = zhc.M(l3d.class);
                            M.m = str;
                            M.C = j;
                            M.A = i;
                            M.r = z3;
                            arrayList.add(M);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(zhc.E(fi6.M0(2131742581, null)));
                    return;
                }
                return;
            }
            arrayList.add(zhc.v(fi6.M0(2131742679, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                zhc e3 = zhc.e(3, fi6.M0(2131742688, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(zhc.E(fi6.M0(2131742740, null)));
            } else {
                zhc e4 = zhc.e(2, fi6.M0(2131742680, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(zhc.E(fi6.M0(2131742743, null)));
            }
            zhc e22 = zhc.e(4, fi6.M0(2131742693, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence b0() {
        return fi6.M0(2131752700, null);
    }

    public void c0(zhc zhcVar, View view) {
        byte b = 1;
        if (zhcVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, b));
            return;
        }
        if (zhcVar.a == 29) {
            Object obj = zhcVar.H;
            if (obj instanceof v51) {
                Bundle j = a37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        lw8 lw8Var = new lw8(this, (byte) 24);
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            yuaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(lw8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(lw8Var);
        }
        this.b = new wa4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            xyb.h(vxb.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (jmc) new c9b(this, (byte) 11), (omc) new ljc(this), (pmc) new ljc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, x2f.c(-1.0f, -1));
        wa4 wa4Var = this.b;
        this.fragmentView = wa4Var;
        return wa4Var;
    }

    public boolean d0(zhc zhcVar, View view) {
        return false;
    }
}
