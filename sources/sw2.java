// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sw2(rl3 rl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = rl3Var;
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
                ix2 ix2Var = (ix2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (e21.a) {
                    ef4.b("sync contacts by alert");
                }
                ix2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                rl3 rl3Var = (rl3) obj2;
                Activity activity = (Activity) obj;
                if (rl3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    rl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        rl3Var.B0 = true;
                        if (!z || !av7.z0(activity)) {
                            if (!z2 || !rl3Var.W1 || !rl3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    rl3Var.C2(true);
                                    break;
                                } else if (activity instanceof sh0) {
                                    qd x = ((sh0) activity).x(R.raw.permission_request_folder, ag6.M0(2131746973, null));
                                    rl3Var.V1 = x;
                                    rl3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                qd qdVar = rj.v(activity, new oi3(rl3Var, b2)).a;
                                rl3Var.V1 = qdVar;
                                rl3Var.showDialog(qdVar);
                                break;
                            }
                        } else {
                            d4f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new a82(new ty1((Object) rl3Var, (Object) activity, (byte) 13), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                yjc yjcVar = (yjc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        yjcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        r78.a(cVar.a, new sb((byte) 5), null, null, null, new op0(cVar, yjcVar, b3), this.c, this.d, new g54((qk4) null, !z ? null : new z55(cVar, yjcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    m75 m75Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    o62 o62Var = new o62(cVar, yjcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        m75Var.getClass();
                        p = m75.p(bArr);
                    }
                    m75.i.execute(new hg2(m75Var, m75Var.l(), p, true, (fkc) o62Var));
                    break;
                }
        }
    }

    public /* synthetic */ sw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
