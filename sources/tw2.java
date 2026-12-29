// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tw2(an3 an3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = an3Var;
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
                if (z21.a) {
                    ug4.b("sync contacts by alert");
                }
                jx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                an3 an3Var = (an3) obj2;
                Activity activity = (Activity) obj;
                if (an3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    an3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        an3Var.E0 = true;
                        if (!z || !oy7.A0(activity)) {
                            if (!z2 || !an3Var.Z1 || !an3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    an3Var.J2(true);
                                    break;
                                } else if (activity instanceof ti0) {
                                    ze x = ((ti0) activity).x(R.raw.permission_request_folder, fj6.M0(2131746831, null));
                                    an3Var.Y1 = x;
                                    an3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                ze zeVar = qk.v(activity, new bk3(an3Var, b2)).a;
                                an3Var.Y1 = zeVar;
                                an3Var.showDialog(zeVar);
                                break;
                            }
                        } else {
                            gyh.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new a82(new ox1(an3Var, activity, (byte) 15), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                nbf nbfVar = (nbf) obj;
                c.V("getSecretPhrase: ready!");
                v4d v4dVar = (v4d) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(v4dVar.public_key)) {
                    if (!v4dVar.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        nbfVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        tb8.a(cVar.a, new tb((byte) 5), null, null, null, new mq0(cVar, nbfVar, b3), this.c, this.d, new i64((s45) null, !z ? null : new r95(cVar, nbfVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    fb5 fb5Var = cVar.c;
                    byte[] bArr = v4dVar.public_key;
                    n62 n62Var = new n62(cVar, nbfVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        fb5Var.getClass();
                        p = fb5.p(bArr);
                    }
                    fb5.i.execute(new lg2(fb5Var, fb5Var.l(), p, true, (ubf) n62Var));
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
