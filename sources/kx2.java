// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kx2(om3 om3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = om3Var;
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
                yx2 yx2Var = (yx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (l21.a) {
                    zf4.b("sync contacts by alert");
                }
                yx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                om3 om3Var = (om3) obj2;
                Activity activity = (Activity) obj;
                if (om3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    om3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        om3Var.B0 = true;
                        if (!z || !gy7.A0(activity)) {
                            if (!z2 || !om3Var.W1 || !om3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    om3Var.C2(true);
                                    break;
                                } else if (activity instanceof di0) {
                                    de x = ((di0) activity).x(R.raw.permission_request_folder, wi6.M0(2131746892, null));
                                    om3Var.V1 = x;
                                    om3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                de deVar = dk.v(activity, new lj3(om3Var, b2)).a;
                                om3Var.V1 = deVar;
                                om3Var.showDialog(deVar);
                                break;
                            }
                        } else {
                            haf.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new b82(new nx1(om3Var, activity, (byte) 15), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                vpc vpcVar = (vpc) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        vpcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        qb8.a(cVar.a, new vb((byte) 5), null, null, null, new xp0(cVar, vpcVar, b3), this.c, this.d, new b64((mn4) null, !z ? null : new m85(cVar, vpcVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    y95 y95Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    o62 o62Var = new o62(cVar, vpcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        y95Var.getClass();
                        p = y95.p(bArr);
                    }
                    y95.i.execute(new yg2(y95Var, y95Var.l(), p, true, (cqc) o62Var));
                    break;
                }
        }
    }

    public /* synthetic */ kx2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
