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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class jhc extends e {
    public ya a;
    public fa4 b;
    public int c;
    public int d;

    public jhc() {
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
    public void Z(ArrayList arrayList, hhc hhcVar) {
        List<a75> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                s75 s75Var = D.c;
                if (s75Var != null) {
                }
            }
            arrayList.add(yfc.v(fg6.M0(2131742607, null)));
            yfc e = yfc.e(1, fg6.M0(2131742609, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(yfc.D(fg6.M0(2131742604, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        s75 s75Var2 = D.c;
                        if (s75Var2 != null) {
                        }
                    }
                }
                yfc e2 = yfc.e(4, fg6.M0(2131742733, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (a75 a75Var : list) {
                        if (a75Var.e) {
                            boolean z2 = j21.a;
                        } else {
                            if (z) {
                                arrayList.add(yfc.D(null));
                                arrayList.add(yfc.v(fg6.M0(2131742622, null)));
                                z = false;
                            }
                            String str = a75Var.a;
                            long j = a75Var.c;
                            int i = a75Var.b;
                            boolean z3 = a75Var.e;
                            int i2 = h1d.b;
                            yfc L = yfc.L(h1d.class);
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
                    arrayList.add(yfc.D(fg6.M0(2131742621, null)));
                    return;
                }
                return;
            }
            arrayList.add(yfc.v(fg6.M0(2131742719, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                yfc e3 = yfc.e(3, fg6.M0(2131742728, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(yfc.D(fg6.M0(2131742780, null)));
            } else {
                yfc e4 = yfc.e(2, fg6.M0(2131742720, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(yfc.D(fg6.M0(2131742783, null)));
            }
            yfc e22 = yfc.e(4, fg6.M0(2131742733, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence a0() {
        return fg6.M0(2131752699, null);
    }

    public void b0(yfc yfcVar, View view) {
        byte b = 1;
        if (yfcVar.d == 1) {
            v51 d = v51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new t51(d, b));
            return;
        }
        if (yfcVar.a == 29) {
            Object obj = yfcVar.H;
            if (obj instanceof q51) {
                Bundle j = ez6.j(6, "chatMode");
                j.putString("business_link", ((q51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    public boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        qu8 qu8Var = new qu8(this, (byte) 24);
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.setBackButtonDrawable(new je0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(qu8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new je0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(qu8Var);
        }
        this.b = new fa4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            qwb.h(svb.a7, null, this.b);
        }
        ya yaVar = new ya(this, this, new x6b(this, (byte) 11), new ihc(this), new ihc(this));
        this.a = yaVar;
        this.b.addView(yaVar, n0f.c(-1.0f, -1));
        fa4 fa4Var = this.b;
        this.fragmentView = fa4Var;
        return fa4Var;
    }
}
