// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ax2(am3 am3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = am3Var;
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
                px2 px2Var = (px2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (o21.a) {
                    lf4.b("sync contacts by alert");
                }
                px2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                am3 am3Var = (am3) obj2;
                Activity activity = (Activity) obj;
                if (am3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    am3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        am3Var.B0 = true;
                        if (!z || !aw7.z0(activity)) {
                            if (!z2 || !am3Var.W1 || !am3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    am3Var.C2(true);
                                    break;
                                } else if (activity instanceof di0) {
                                    ce x = ((di0) activity).x(R.raw.permission_request_folder, jh6.M0(2131746957, null));
                                    am3Var.V1 = x;
                                    am3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                ce ceVar = ck.v(activity, new zi3(am3Var, b2)).a;
                                am3Var.V1 = ceVar;
                                am3Var.showDialog(ceVar);
                                break;
                            }
                        } else {
                            t4f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new g82(new tx1((Object) am3Var, (Object) activity, (byte) 14), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                qkc qkcVar = (qkc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        qkcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        t88.a(cVar.a, new ub((byte) 5), null, null, null, new zp0(cVar, qkcVar, b3), this.c, this.d, new m54((wk4) null, !z ? null : new j75(cVar, qkcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    w85 w85Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    u62 u62Var = new u62(cVar, qkcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        w85Var.getClass();
                        p = w85.p(bArr);
                    }
                    w85.i.execute(new pg2(w85Var, w85Var.l(), p, true, (xkc) u62Var));
                    break;
                }
        }
    }

    public /* synthetic */ ax2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
