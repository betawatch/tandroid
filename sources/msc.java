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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class msc extends e {
    public za a;
    public je4 b;
    public int c;
    public int d;

    public msc() {
        super(null);
        this.c = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        h39 h39Var = new h39(this, (byte) 25);
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setBackButtonDrawable(new af0(false));
            this.simpleActionBar.setTitle(h0());
            this.simpleActionBar.setActionBarMenuOnItemClick(h39Var);
        } else {
            this.actionBar.setBackButtonDrawable(new af0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(h0());
            this.actionBar.setActionBarMenuOnItemClick(h39Var);
        }
        this.b = new je4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            m7c.h(j6c.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (rvc) new bhb(this, (byte) 11), (wvc) new lsc(this), (xvc) new lsc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, zdf.c(-1.0f, -1));
        je4 je4Var = this.b;
        this.fragmentView = je4Var;
        return je4Var;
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
    public void g0(ArrayList arrayList, ksc kscVar) {
        List<od5> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                ge5 ge5Var = D.c;
                if (ge5Var != null) {
                }
            }
            arrayList.add(zqc.v(on6.M0(2131742529, null)));
            zqc e = zqc.e(1, on6.M0(2131742531, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(zqc.E(on6.M0(2131742526, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        ge5 ge5Var2 = D.c;
                        if (ge5Var2 != null) {
                        }
                    }
                }
                zqc e2 = zqc.e(4, on6.M0(2131742656, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.L;
                if (list.isEmpty()) {
                    for (od5 od5Var : list) {
                        if (od5Var.e) {
                            boolean z2 = g31.a;
                        } else {
                            if (z) {
                                arrayList.add(zqc.E(null));
                                arrayList.add(zqc.v(on6.M0(2131742545, null)));
                                z = false;
                            }
                            String str = od5Var.a;
                            long j = od5Var.c;
                            int i = od5Var.b;
                            boolean z3 = od5Var.e;
                            int i2 = hed.b;
                            zqc M = zqc.M(hed.class);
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
                    arrayList.add(zqc.E(on6.M0(2131742544, null)));
                    return;
                }
                return;
            }
            arrayList.add(zqc.v(on6.M0(2131742642, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                zqc e3 = zqc.e(3, on6.M0(2131742651, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(zqc.E(on6.M0(2131742704, null)));
            } else {
                zqc e4 = zqc.e(2, on6.M0(2131742643, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(zqc.E(on6.M0(2131742707, null)));
            }
            zqc e22 = zqc.e(4, on6.M0(2131742656, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence h0() {
        return on6.M0(2131752700, null);
    }

    public void i0(zqc zqcVar, View view) {
        byte b = 1;
        if (zqcVar.d == 1) {
            r61 d = r61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new p61(d, b));
            return;
        }
        if (zqcVar.a == 29) {
            Object obj = zqcVar.H;
            if (obj instanceof m61) {
                Bundle j = le9.j(6, "chatMode");
                j.putString("business_link", ((m61) obj).a.link);
                presentFragment(new zw1(j));
            }
        }
    }

    public boolean j0(zqc zqcVar, View view) {
        return false;
    }
}
