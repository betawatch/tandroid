// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uz2(gq3 gq3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = gq3Var;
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
                j03 j03Var = (j03) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g41.a) {
                    tk4.b("sync contacts by alert");
                }
                j03Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                gq3 gq3Var = (gq3) obj2;
                Activity activity = (Activity) obj;
                if (gq3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    gq3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        gq3Var.E0 = true;
                        if (!z || !s48.A0(activity)) {
                            if (!z2 || !gq3Var.Z1 || !gq3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    gq3Var.J2(true);
                                    break;
                                } else if (activity instanceof pj0) {
                                    ef x = ((pj0) activity).x(R.raw.permission_request_folder, xo6.M0(2131746861, null));
                                    gq3Var.Y1 = x;
                                    gq3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                ef efVar = el.v(activity, new fn3(gq3Var, b2)).a;
                                gq3Var.Y1 = efVar;
                                gq3Var.showDialog(efVar);
                                break;
                            }
                        } else {
                            hkf.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new ga2(new ww1(gq3Var, activity, (byte) 16), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                dyc dycVar = (dyc) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        dycVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        ei8.a(cVar.a, new vb((byte) 5), null, null, null, new pr0(cVar, dycVar, b3), this.c, this.d, new da4((rb5) null, !z ? null : new be5(cVar, dycVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    pf5 pf5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    t82 t82Var = new t82(cVar, dycVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        pf5Var.getClass();
                        p = pf5.p(bArr);
                    }
                    pf5.i.execute(new fj2(pf5Var, pf5Var.l(), p, true, (kyc) t82Var));
                    break;
                }
        }
    }

    public /* synthetic */ uz2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
