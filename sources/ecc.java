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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ecc extends e {
    public va a;
    public k84 b;
    public int c;
    public int d;

    public ecc() {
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
    public void X(ArrayList arrayList, ccc cccVar) {
        List<y35> list;
        c C = c.C(this.currentAccount);
        TL_wallet.WalletState walletState = C.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                h45 h45Var = C.c;
                if (h45Var != null) {
                }
            }
            arrayList.add(tac.u(sc6.M0(2131742657, null)));
            tac e = tac.e(1, sc6.M0(2131742659, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(tac.C(sc6.M0(2131742654, null)));
            TL_wallet.WalletState walletState2 = C.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        h45 h45Var2 = C.c;
                        if (h45Var2 != null) {
                        }
                    }
                }
                tac e2 = tac.e(4, sc6.M0(2131742783, null));
                e2.s = true;
                arrayList.add(e2);
                list = C.K;
                if (list.isEmpty()) {
                    for (y35 y35Var : list) {
                        if (y35Var.e) {
                            boolean z2 = g11.a;
                        } else {
                            if (z) {
                                arrayList.add(tac.C(null));
                                arrayList.add(tac.u(sc6.M0(2131742672, null)));
                                z = false;
                            }
                            String str = y35Var.a;
                            long j = y35Var.c;
                            int i = y35Var.b;
                            boolean z3 = y35Var.e;
                            int i2 = awc.b;
                            tac K = tac.K(awc.class);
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
                    arrayList.add(tac.C(sc6.M0(2131742671, null)));
                    return;
                }
                return;
            }
            dp1.o(2131742769, null, arrayList);
            TL_wallet.WalletState walletState3 = C.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                tac e3 = tac.e(3, sc6.M0(2131742778, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(tac.C(sc6.M0(2131742830, null)));
            } else {
                tac e4 = tac.e(2, sc6.M0(2131742770, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(tac.C(sc6.M0(2131742833, null)));
            }
            tac e22 = tac.e(4, sc6.M0(2131742783, null));
            e22.s = true;
            arrayList.add(e22);
            list = C.K;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence Y() {
        return sc6.M0(2131752698, null);
    }

    public void Z(tac tacVar, View view) {
        byte b = 1;
        if (tacVar.d == 1) {
            s41 d = s41.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new q41(d, b));
            return;
        }
        if (tacVar.a == 29) {
            Object obj = tacVar.H;
            if (obj instanceof n41) {
                Bundle j = uv6.j(6, "chatMode");
                j.putString("business_link", ((n41) obj).a.link);
                presentFragment(new cv1(j));
            }
        }
    }

    public boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        xp8 xp8Var = new xp8(this, (byte) 25);
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.setBackButtonDrawable(new gd0(false));
            this.simpleActionBar.setTitle(Y());
            this.simpleActionBar.setActionBarMenuOnItemClick(xp8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new gd0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(Y());
            this.actionBar.setActionBarMenuOnItemClick(xp8Var);
        }
        this.b = new k84(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            nrb.h(pqb.a7, null, this.b);
        }
        va vaVar = new va(this, this, new bbb(this, (byte) 9), new dcc(this), new dcc(this));
        this.a = vaVar;
        this.b.addView(vaVar, que.c(-1.0f, -1));
        k84 k84Var = this.b;
        this.fragmentView = k84Var;
        return k84Var;
    }
}
