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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class chc extends e {
    public wa a;
    public ba4 b;
    public int c;
    public int d;

    public chc() {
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
    public void Z(ArrayList arrayList, ahc ahcVar) {
        List<u65> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                m75 m75Var = D.c;
                if (m75Var != null) {
                }
            }
            arrayList.add(rfc.v(ag6.M0(2131742606, null)));
            rfc e = rfc.e(1, ag6.M0(2131742608, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(rfc.D(ag6.M0(2131742603, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        m75 m75Var2 = D.c;
                        if (m75Var2 != null) {
                        }
                    }
                }
                rfc e2 = rfc.e(4, ag6.M0(2131742732, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (u65 u65Var : list) {
                        if (u65Var.e) {
                            boolean z2 = e21.a;
                        } else {
                            if (z) {
                                arrayList.add(rfc.D(null));
                                arrayList.add(rfc.v(ag6.M0(2131742621, null)));
                                z = false;
                            }
                            String str = u65Var.a;
                            long j = u65Var.c;
                            int i = u65Var.b;
                            boolean z3 = u65Var.e;
                            int i2 = a1d.b;
                            rfc L = rfc.L(a1d.class);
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
                    arrayList.add(rfc.D(ag6.M0(2131742620, null)));
                    return;
                }
                return;
            }
            cq1.p(2131742718, null, arrayList);
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                rfc e3 = rfc.e(3, ag6.M0(2131742727, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(rfc.D(ag6.M0(2131742779, null)));
            } else {
                rfc e4 = rfc.e(2, ag6.M0(2131742719, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(rfc.D(ag6.M0(2131742782, null)));
            }
            rfc e22 = rfc.e(4, ag6.M0(2131742732, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence a0() {
        return ag6.M0(2131752698, null);
    }

    public void b0(rfc rfcVar, View view) {
        byte b = 1;
        if (rfcVar.d == 1) {
            q51 d = q51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new o51(d, b));
            return;
        }
        if (rfcVar.a == 29) {
            Object obj = rfcVar.H;
            if (obj instanceof l51) {
                Bundle j = wx6.j(6, "chatMode");
                j.putString("business_link", ((l51) obj).a.link);
                presentFragment(new bw1(j));
            }
        }
    }

    public boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        ku8 ku8Var = new ku8(this, (byte) 24);
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.setBackButtonDrawable(new ee0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(ku8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ee0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(ku8Var);
        }
        this.b = new ba4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            jwb.h(lvb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new o6b(this, (byte) 11), new bhc(this), new bhc(this));
        this.a = waVar;
        this.b.addView(waVar, j0f.c(-1.0f, -1));
        ba4 ba4Var = this.b;
        this.fragmentView = ba4Var;
        return ba4Var;
    }
}
