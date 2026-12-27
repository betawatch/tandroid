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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class mce extends e {
    public za a;
    public ff4 b;
    public int c;
    public int d;

    public mce() {
        super(null);
        this.c = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t39 t39Var = new t39(this, (byte) 24);
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            o3bVar.setBackButtonDrawable(new yf0(false));
            this.simpleActionBar.setTitle(i0());
            this.simpleActionBar.setActionBarMenuOnItemClick(t39Var);
        } else {
            this.actionBar.setBackButtonDrawable(new yf0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(i0());
            this.actionBar.setActionBarMenuOnItemClick(t39Var);
        }
        this.b = new ff4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            hrd.h(fqd.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (xfe) new thb(this, (byte) 11), (cge) new lce(this), (dge) new lce(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, hyg.c(-1.0f, -1));
        ff4 ff4Var = this.b;
        this.fragmentView = ff4Var;
        return ff4Var;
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
    public void h0(ArrayList arrayList, kce kceVar) {
        List<pe5> list;
        c F = c.F(this.currentAccount);
        TL_wallet.WalletState walletState = F.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                ff5 ff5Var = F.c;
                if (ff5Var != null) {
                }
            }
            arrayList.add(zae.v(oo6.M0(2131742456, null)));
            zae e = zae.e(1, oo6.M0(2131742458, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(zae.E(oo6.M0(2131742453, null)));
            TL_wallet.WalletState walletState2 = F.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        ff5 ff5Var2 = F.c;
                        if (ff5Var2 != null) {
                        }
                    }
                }
                zae e2 = zae.e(4, oo6.M0(2131742583, null));
                e2.s = true;
                arrayList.add(e2);
                list = F.L;
                if (list.isEmpty()) {
                    for (pe5 pe5Var : list) {
                        if (pe5Var.e) {
                            boolean z2 = z31.a;
                        } else {
                            if (z) {
                                arrayList.add(zae.E(null));
                                arrayList.add(zae.v(oo6.M0(2131742472, null)));
                                z = false;
                            }
                            String str = pe5Var.a;
                            long j = pe5Var.c;
                            int i = pe5Var.b;
                            boolean z3 = pe5Var.e;
                            int i2 = pye.b;
                            zae M = zae.M(pye.class);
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
                    arrayList.add(zae.E(oo6.M0(2131742471, null)));
                    return;
                }
                return;
            }
            arrayList.add(zae.v(oo6.M0(2131742569, null)));
            TL_wallet.WalletState walletState3 = F.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                zae e3 = zae.e(3, oo6.M0(2131742578, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(zae.E(oo6.M0(2131742631, null)));
            } else {
                zae e4 = zae.e(2, oo6.M0(2131742570, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(zae.E(oo6.M0(2131742634, null)));
            }
            zae e22 = zae.e(4, oo6.M0(2131742583, null));
            e22.s = true;
            arrayList.add(e22);
            list = F.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence i0() {
        return oo6.M0(2131752668, null);
    }

    public void j0(zae zaeVar, View view) {
        byte b = 1;
        if (zaeVar.d == 1) {
            k71 d = k71.d(this.currentAccount);
            iqc iqcVar = new iqc();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            iqcVar.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(iqcVar, new i71(d, b));
            return;
        }
        if (zaeVar.a == 29) {
            Object obj = zaeVar.H;
            if (obj instanceof f71) {
                Bundle i = dd9.i(6, "chatMode");
                i.putString("business_link", ((f71) obj).a.link);
                presentFragment(new qx1(i));
            }
        }
    }

    public boolean k0(zae zaeVar, View view) {
        return false;
    }
}
