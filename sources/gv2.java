// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gv2(gk3 gk3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = gk3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                wv2 wv2Var = (wv2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g11.a) {
                    ed4.b("sync contacts by alert");
                }
                wv2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                gk3 gk3Var = (gk3) obj2;
                Activity activity = (Activity) obj;
                if (gk3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    gk3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        gk3Var.B0 = true;
                        if (!z || !ur7.F0(activity)) {
                            if (!z2 || !gk3Var.W1 || !gk3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    gk3Var.B2(true);
                                    break;
                                } else if (activity instanceof ug0) {
                                    id x = ((ug0) activity).x(R.raw.permission_request_folder, xd6.M0(2131747018, null));
                                    gk3Var.V1 = x;
                                    gk3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                id idVar = jj.v(activity, new ch3(gk3Var, b2)).a;
                                gk3Var.V1 = idVar;
                                gk3Var.showDialog(idVar);
                                break;
                            }
                        } else {
                            e0f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new t62(new ux1((Object) gk3Var, (Object) activity, (byte) 13), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                ggc ggcVar = (ggc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        ggcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        n48.a(cVar.a, new sb((byte) 5), null, null, null, new qo0(cVar, ggcVar, b3), this.c, this.d, new o34((qm4) null, !z ? null : new y35(cVar, ggcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    l55 l55Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    j52 j52Var = new j52(cVar, ggcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        l55Var.getClass();
                        p = l55.p(bArr);
                    }
                    l55.i.execute(new bf2(l55Var, l55Var.l(), p, true, (ngc) j52Var));
                    break;
                }
        }
    }

    public /* synthetic */ gv2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
