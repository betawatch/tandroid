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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class tjc extends e {
    public za a;
    public ya4 b;
    public int c;
    public int d;

    public tjc() {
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
    public void a0(ArrayList arrayList, rjc rjcVar) {
        List<x85> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                p95 p95Var = D.c;
                if (p95Var != null) {
                }
            }
            arrayList.add(gic.v(hi6.M0(2131742567, null)));
            gic e = gic.e(1, hi6.M0(2131742569, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(gic.E(hi6.M0(2131742564, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        p95 p95Var2 = D.c;
                        if (p95Var2 != null) {
                        }
                    }
                }
                gic e2 = gic.e(4, hi6.M0(2131742693, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.L;
                if (list.isEmpty()) {
                    for (x85 x85Var : list) {
                        if (x85Var.e) {
                            boolean z2 = o21.a;
                        } else {
                            if (z) {
                                arrayList.add(gic.E(null));
                                arrayList.add(gic.v(hi6.M0(2131742582, null)));
                                z = false;
                            }
                            String str = x85Var.a;
                            long j = x85Var.c;
                            int i = x85Var.b;
                            boolean z3 = x85Var.e;
                            int i2 = v3d.b;
                            gic M = gic.M(v3d.class);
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
                    arrayList.add(gic.E(hi6.M0(2131742581, null)));
                    return;
                }
                return;
            }
            arrayList.add(gic.v(hi6.M0(2131742679, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                gic e3 = gic.e(3, hi6.M0(2131742688, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(gic.E(hi6.M0(2131742740, null)));
            } else {
                gic e4 = gic.e(2, hi6.M0(2131742680, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(gic.E(hi6.M0(2131742743, null)));
            }
            gic e22 = gic.e(4, hi6.M0(2131742693, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence b0() {
        return hi6.M0(2131752700, null);
    }

    public void c0(gic gicVar, View view) {
        byte b = 1;
        if (gicVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, b));
            return;
        }
        if (gicVar.a == 29) {
            Object obj = gicVar.H;
            if (obj instanceof v51) {
                Bundle j = d37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        ow8 ow8Var = new ow8(this, (byte) 24);
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(ow8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(ow8Var);
        }
        this.b = new ya4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            ezb.h(cyb.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (qmc) new f9b(this, (byte) 11), (vmc) new sjc(this), (wmc) new sjc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, h3f.c(-1.0f, -1));
        ya4 ya4Var = this.b;
        this.fragmentView = ya4Var;
        return ya4Var;
    }

    public boolean d0(gic gicVar, View view) {
        return false;
    }
}
