// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tw2(sl3 sl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = sl3Var;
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
                jx2 jx2Var = (jx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (e21.a) {
                    ve4.b("sync contacts by alert");
                }
                jx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                sl3 sl3Var = (sl3) obj2;
                Activity activity = (Activity) obj;
                if (sl3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    sl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        sl3Var.B0 = true;
                        if (!z || !ot7.z0(activity)) {
                            if (!z2 || !sl3Var.W1 || !sl3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    sl3Var.C2(true);
                                    break;
                                } else if (activity instanceof sh0) {
                                    qd x = ((sh0) activity).x(R.raw.permission_request_folder, qf6.M0(2131747013, null));
                                    sl3Var.V1 = x;
                                    sl3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                qd qdVar = rj.v(activity, new pi3(sl3Var, b2)).a;
                                sl3Var.V1 = qdVar;
                                sl3Var.showDialog(qdVar);
                                break;
                            }
                        } else {
                            h2f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new b82(new uy1((Object) sl3Var, (Object) activity, (byte) 13), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                jic jicVar = (jic) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        jicVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        i68.a(cVar.a, new sb((byte) 5), null, null, null, new op0(cVar, jicVar, b3), this.c, this.d, new g54((vl4) null, !z ? null : new r55(cVar, jicVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    e75 e75Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    p62 p62Var = new p62(cVar, jicVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        e75Var.getClass();
                        p = e75.p(bArr);
                    }
                    e75.i.execute(new ig2(e75Var, e75Var.l(), p, true, (qic) p62Var));
                    break;
                }
        }
    }

    public /* synthetic */ tw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
