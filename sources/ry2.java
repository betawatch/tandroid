// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ry2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ry2(bp3 bp3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = bp3Var;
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
                gz2 gz2Var = (gz2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g31.a) {
                    pj4.b("sync contacts by alert");
                }
                gz2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                bp3 bp3Var = (bp3) obj2;
                Activity activity = (Activity) obj;
                if (bp3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    bp3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        bp3Var.E0 = true;
                        if (!z || !e38.y0(activity)) {
                            if (!z2 || !bp3Var.Z1 || !bp3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    bp3Var.J2(true);
                                    break;
                                } else if (activity instanceof pi0) {
                                    ee x = ((pi0) activity).x(R.raw.permission_request_folder, on6.M0(2131746905, null));
                                    bp3Var.Y1 = x;
                                    bp3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                ee eeVar = ek.v(activity, new am3(bp3Var, b2)).a;
                                bp3Var.Y1 = eeVar;
                                bp3Var.showDialog(eeVar);
                                break;
                            }
                        } else {
                            uhf.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new j92(new py1((Object) bp3Var, (Object) activity, (byte) 14), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                rvc rvcVar = (rvc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        rvcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        sg8.a(cVar.a, new vb((byte) 5), null, null, null, new pq0(cVar, rvcVar, b3), this.c, this.d, new w84((cp4) null, !z ? null : new sc5(cVar, rvcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    ge5 ge5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    w72 w72Var = new w72(cVar, rvcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        ge5Var.getClass();
                        p = ge5.p(bArr);
                    }
                    ge5.i.execute(new bi2(ge5Var, ge5Var.l(), p, true, (yvc) w72Var));
                    break;
                }
        }
    }

    public /* synthetic */ ry2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
