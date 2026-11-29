// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bw2(bl3 bl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = bl3Var;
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
                rw2 rw2Var = (rw2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (f21.a) {
                    fd4.b("sync contacts by alert");
                }
                rw2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                bl3 bl3Var = (bl3) obj2;
                Activity activity = (Activity) obj;
                if (bl3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    bl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        bl3Var.B0 = true;
                        if (!z || !xq7.F0(activity)) {
                            if (!z2 || !bl3Var.W1 || !bl3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    bl3Var.C2(true);
                                    break;
                                } else if (activity instanceof uh0) {
                                    ie x = ((uh0) activity).x(R.raw.permission_request_folder, nd6.M0(2131746994, null));
                                    bl3Var.V1 = x;
                                    bl3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                ie ieVar = jk.v(activity, new zh3(bl3Var, b2)).a;
                                bl3Var.V1 = ieVar;
                                bl3Var.showDialog(ieVar);
                                break;
                            }
                        } else {
                            wye.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new p72(new ox1((Object) bl3Var, (Object) activity, (byte) 14), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                kfc kfcVar = (kfc) obj;
                c.P("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        kfcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.P("getSecretPhrase: exportSecretPhrase through password request");
                        q38.a(cVar.a, new sb((byte) 5), null, null, null, new qp0(cVar, kfcVar, b3), this.c, this.d, new h44((qi4) null, !z ? null : new y35(cVar, kfcVar)));
                        break;
                    }
                } else {
                    c.P("getSecretPhrase: device has secured phrase, requesting");
                    d55 d55Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    f62 f62Var = new f62(cVar, kfcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        d55Var.getClass();
                        p = d55.p(bArr);
                    }
                    d55.i.execute(new xf2(d55Var, d55Var.l(), p, true, (rfc) f62Var));
                    break;
                }
        }
    }

    public /* synthetic */ bw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
