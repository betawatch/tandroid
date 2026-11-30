// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ev2(dk3 dk3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = dk3Var;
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
                uv2 uv2Var = (uv2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g11.a) {
                    yc4.b("sync contacts by alert");
                }
                uv2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                dk3 dk3Var = (dk3) obj2;
                Activity activity = (Activity) obj;
                if (dk3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    dk3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        dk3Var.B0 = true;
                        if (!z || !nq7.F0(activity)) {
                            if (!z2 || !dk3Var.W1 || !dk3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    dk3Var.B2(true);
                                    break;
                                } else if (activity instanceof ug0) {
                                    hd x = ((ug0) activity).x(R.raw.permission_request_folder, sc6.M0(2131747018, null));
                                    dk3Var.V1 = x;
                                    dk3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                hd hdVar = ij.v(activity, new zg3(dk3Var, b2)).a;
                                dk3Var.V1 = hdVar;
                                dk3Var.showDialog(hdVar);
                                break;
                            }
                        } else {
                            kye.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new s62(new ux1((Object) dk3Var, (Object) activity, (byte) 13), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                zec zecVar = (zec) obj;
                c.P("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        zecVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.P("getSecretPhrase: exportSecretPhrase through password request");
                        g38.a(cVar.a, new rb((byte) 5), null, null, null, new qo0(cVar, zecVar, b3), this.c, this.d, new l34((lm4) null, !z ? null : new d35(cVar, zecVar)));
                        break;
                    }
                } else {
                    c.P("getSecretPhrase: device has secured phrase, requesting");
                    h45 h45Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    k52 k52Var = new k52(cVar, zecVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        h45Var.getClass();
                        p = h45.p(bArr);
                    }
                    h45.i.execute(new af2(h45Var, h45Var.l(), p, true, (gfc) k52Var));
                    break;
                }
        }
    }

    public /* synthetic */ ev2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
