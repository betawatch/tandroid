// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mz2(zp3 zp3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = zp3Var;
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
                b03 b03Var = (b03) obj2;
                HashMap hashMap = (HashMap) obj;
                if (a41.a) {
                    mk4.b("sync contacts by alert");
                }
                b03Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                zp3 zp3Var = (zp3) obj2;
                Activity activity = (Activity) obj;
                if (zp3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    zp3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        zp3Var.E0 = true;
                        if (!z || !n48.A0(activity)) {
                            if (!z2 || !zp3Var.Z1 || !zp3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    zp3Var.J2(true);
                                    break;
                                } else if (activity instanceof mj0) {
                                    df x = ((mj0) activity).x(R.raw.permission_request_folder, qo6.M0(2131746864, null));
                                    zp3Var.Y1 = x;
                                    zp3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                df dfVar = dl.v(activity, new ym3(zp3Var, b2)).a;
                                zp3Var.Y1 = dfVar;
                                zp3Var.showDialog(dfVar);
                                break;
                            }
                        } else {
                            o3h.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new z92(new pw1(zp3Var, activity, (byte) 16), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                jhe jheVar = (jhe) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        jheVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        zh8.a(cVar.a, new vb((byte) 5), null, null, null, new kr0(cVar, jheVar, b3), this.c, this.d, new x94((lb5) null, !z ? null : new ud5(cVar, jheVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    hf5 hf5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    m82 m82Var = new m82(cVar, jheVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        hf5Var.getClass();
                        p = hf5.p(bArr);
                    }
                    hf5.i.execute(new wi2(hf5Var, hf5Var.l(), p, true, (qhe) m82Var));
                    break;
                }
        }
    }

    public /* synthetic */ mz2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
