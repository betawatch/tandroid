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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class pcc extends e {
    public wa a;
    public e94 b;
    public int c;
    public int d;

    public pcc() {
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
    public void Z(ArrayList arrayList, ncc nccVar) {
        List<u45> list;
        c C = c.C(this.currentAccount);
        TL_wallet.WalletState walletState = C.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                d55 d55Var = C.c;
                if (d55Var != null) {
                }
            }
            arrayList.add(ebc.u(nd6.M0(2131742633, null)));
            ebc e = ebc.e(1, nd6.M0(2131742635, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(ebc.C(nd6.M0(2131742630, null)));
            TL_wallet.WalletState walletState2 = C.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        d55 d55Var2 = C.c;
                        if (d55Var2 != null) {
                        }
                    }
                }
                ebc e2 = ebc.e(4, nd6.M0(2131742759, null));
                e2.s = true;
                arrayList.add(e2);
                list = C.K;
                if (list.isEmpty()) {
                    for (u45 u45Var : list) {
                        if (u45Var.e) {
                            boolean z2 = f21.a;
                        } else {
                            if (z) {
                                arrayList.add(ebc.C(null));
                                arrayList.add(ebc.u(nd6.M0(2131742648, null)));
                                z = false;
                            }
                            String str = u45Var.a;
                            long j = u45Var.c;
                            int i = u45Var.b;
                            boolean z3 = u45Var.e;
                            int i2 = kwc.b;
                            ebc K = ebc.K(kwc.class);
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
                    arrayList.add(ebc.C(nd6.M0(2131742647, null)));
                    return;
                }
                return;
            }
            bq1.o(2131742745, null, arrayList);
            TL_wallet.WalletState walletState3 = C.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                ebc e3 = ebc.e(3, nd6.M0(2131742754, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(ebc.C(nd6.M0(2131742806, null)));
            } else {
                ebc e4 = ebc.e(2, nd6.M0(2131742746, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(ebc.C(nd6.M0(2131742809, null)));
            }
            ebc e22 = ebc.e(4, nd6.M0(2131742759, null));
            e22.s = true;
            arrayList.add(e22);
            list = C.K;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence a0() {
        return nd6.M0(2131752674, null);
    }

    public void b0(ebc ebcVar, View view) {
        byte b = 1;
        if (ebcVar.d == 1) {
            r51 d = r51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new p51(d, b));
            return;
        }
        if (ebcVar.a == 29) {
            Object obj = ebcVar.H;
            if (obj instanceof m51) {
                Bundle j = ow6.j(6, "chatMode");
                j.putString("business_link", ((m51) obj).a.link);
                presentFragment(new zv1(j));
            }
        }
    }

    public boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        eq8 eq8Var = new eq8(this, (byte) 25);
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.setBackButtonDrawable(new ge0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(eq8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ge0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(eq8Var);
        }
        this.b = new e94(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            asb.h(brb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new jbb(this, (byte) 9), new occ(this), new occ(this));
        this.a = waVar;
        this.b.addView(waVar, dve.c(-1.0f, -1));
        e94 e94Var = this.b;
        this.fragmentView = e94Var;
        return e94Var;
    }
}
