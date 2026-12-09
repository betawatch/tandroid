// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cx2(bm3 bm3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = bm3Var;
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
                sx2 sx2Var = (sx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (o21.a) {
                    mf4.b("sync contacts by alert");
                }
                sx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                bm3 bm3Var = (bm3) obj2;
                Activity activity = (Activity) obj;
                if (bm3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    bm3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        bm3Var.B0 = true;
                        if (!z || !mw7.z0(activity)) {
                            if (!z2 || !bm3Var.W1 || !bm3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    bm3Var.B2(true);
                                    break;
                                } else if (activity instanceof ci0) {
                                    de x = ((ci0) activity).x(R.raw.permission_request_folder, kh6.M0(2131746965, null));
                                    bm3Var.V1 = x;
                                    bm3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                de deVar = dk.v(activity, new aj3(bm3Var, b2)).a;
                                bm3Var.V1 = deVar;
                                bm3Var.showDialog(deVar);
                                break;
                            }
                        } else {
                            c5f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new j82(new xx1((Object) bm3Var, (Object) activity, (byte) 14), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                zkc zkcVar = (zkc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        zkcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        d98.a(cVar.a, new vb((byte) 5), null, null, null, new yp0(cVar, zkcVar, b3), this.c, this.d, new o54((ok4) null, !z ? null : new j75(cVar, zkcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    x85 x85Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    x62 x62Var = new x62(cVar, zkcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        x85Var.getClass();
                        p = x85.p(bArr);
                    }
                    x85.i.execute(new qg2(x85Var, x85Var.l(), p, true, (glc) x62Var));
                    break;
                }
        }
    }

    public /* synthetic */ cx2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
