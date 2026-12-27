// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lz2(yp3 yp3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = yp3Var;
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
                a03 a03Var = (a03) obj2;
                HashMap hashMap = (HashMap) obj;
                if (z31.a) {
                    lk4.b("sync contacts by alert");
                }
                a03Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                yp3 yp3Var = (yp3) obj2;
                Activity activity = (Activity) obj;
                if (yp3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    yp3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        yp3Var.E0 = true;
                        if (!z || !z38.A0(activity)) {
                            if (!z2 || !yp3Var.Z1 || !yp3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    yp3Var.J2(true);
                                    break;
                                } else if (activity instanceof mj0) {
                                    df x = ((mj0) activity).x(R.raw.permission_request_folder, oo6.M0(2131746864, null));
                                    yp3Var.Y1 = x;
                                    yp3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                df dfVar = dl.v(activity, new xm3(yp3Var, b2)).a;
                                yp3Var.Y1 = dfVar;
                                yp3Var.showDialog(dfVar);
                                break;
                            }
                        } else {
                            a2h.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new y92(new ow1(yp3Var, activity, (byte) 16), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                xfe xfeVar = (xfe) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        xfeVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        zg8.a(cVar.a, new vb((byte) 5), null, null, null, new kr0(cVar, xfeVar, b3), this.c, this.d, new w94((kb5) null, !z ? null : new td5(cVar, xfeVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    ff5 ff5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    l82 l82Var = new l82(cVar, xfeVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        ff5Var.getClass();
                        p = ff5.p(bArr);
                    }
                    ff5.i.execute(new vi2(ff5Var, ff5Var.l(), p, true, (ege) l82Var));
                    break;
                }
        }
    }

    public /* synthetic */ lz2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
