// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sz2(eq3 eq3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = eq3Var;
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
                h03 h03Var = (h03) obj2;
                HashMap hashMap = (HashMap) obj;
                if (e41.a) {
                    rk4.b("sync contacts by alert");
                }
                h03Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                eq3 eq3Var = (eq3) obj2;
                Activity activity = (Activity) obj;
                if (eq3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    eq3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        eq3Var.E0 = true;
                        if (!z || !e48.A0(activity)) {
                            if (!z2 || !eq3Var.Z1 || !eq3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    eq3Var.J2(true);
                                    break;
                                } else if (activity instanceof pj0) {
                                    ef x = ((pj0) activity).x(R.raw.permission_request_folder, uo6.M0(2131746864, null));
                                    eq3Var.Y1 = x;
                                    eq3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                ef efVar = el.v(activity, new dn3(eq3Var, b2)).a;
                                eq3Var.Y1 = efVar;
                                eq3Var.showDialog(efVar);
                                break;
                            }
                        } else {
                            zif.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new ea2(new uw1(eq3Var, activity, (byte) 16), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                vwc vwcVar = (vwc) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        vwcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        eh8.a(cVar.a, new vb((byte) 5), null, null, null, new or0(cVar, vwcVar, b3), this.c, this.d, new ba4((w85) null, !z ? null : new xd5(cVar, vwcVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    lf5 lf5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    r82 r82Var = new r82(cVar, vwcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        lf5Var.getClass();
                        p = lf5.p(bArr);
                    }
                    lf5.i.execute(new dj2(lf5Var, lf5Var.l(), p, true, (cxc) r82Var));
                    break;
                }
        }
    }

    public /* synthetic */ sz2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
