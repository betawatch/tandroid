// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nx2(om3 om3Var, boolean z, boolean z2, boolean z3, Activity activity) {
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
                by2 by2Var = (by2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (o21.a) {
                    cg4.b("sync contacts by alert");
                }
                by2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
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
                        if (!z || !dx7.z0(activity)) {
                            if (!z2 || !om3Var.W1 || !om3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    om3Var.C2(true);
                                    break;
                                } else if (activity instanceof di0) {
                                    de x = ((di0) activity).x(R.raw.permission_request_folder, ki6.M0(2131746941, null));
                                    om3Var.V1 = x;
                                    om3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                de deVar = dk.v(activity, new mj3(om3Var, b2)).a;
                                om3Var.V1 = deVar;
                                om3Var.showDialog(deVar);
                                break;
                            }
                        } else {
                            b7f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new g82(new ux1((Object) om3Var, (Object) activity, (byte) 14), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                vmc vmcVar = (vmc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        vmcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        ba8.a(cVar.a, new vb((byte) 5), null, null, null, new zp0(cVar, vmcVar, b3), this.c, this.d, new d64((ll4) null, !z ? null : new e85(cVar, vmcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    s95 s95Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    u62 u62Var = new u62(cVar, vmcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        s95Var.getClass();
                        p = s95.p(bArr);
                    }
                    s95.i.execute(new yg2(s95Var, s95Var.l(), p, true, (cnc) u62Var));
                    break;
                }
        }
    }

    public /* synthetic */ nx2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
