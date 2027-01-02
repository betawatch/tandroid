// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gu2(dk3 dk3Var, boolean z, boolean z2, boolean z3, Activity activity) {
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
                wu2 wu2Var = (wu2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (i21.a) {
                    xc4.b("sync contacts by alert");
                }
                wu2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                dk3 dk3Var = (dk3) obj2;
                Activity activity = (Activity) obj;
                if (dk3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    dk3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        dk3Var.E0 = true;
                        if (!z || !tr7.A0(activity)) {
                            if (!z2 || !dk3Var.Z1 || !dk3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    dk3Var.J2(true);
                                    break;
                                } else if (activity instanceof mi0) {
                                    bf x = ((mi0) activity).x(R.raw.permission_request_folder, md6.M0(2131746831, null));
                                    dk3Var.Y1 = x;
                                    dk3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                bf bfVar = sk.v(activity, new hh3(dk3Var, b2)).a;
                                dk3Var.Y1 = bfVar;
                                dk3Var.showDialog(bfVar);
                                break;
                            }
                        } else {
                            s6i.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new h62(new aw1(dk3Var, activity, (byte) 15), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                qjf qjfVar = (qjf) obj;
                c.V("getSecretPhrase: ready!");
                fcd fcdVar = (fcd) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(fcdVar.public_key)) {
                    if (!fcdVar.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        qjfVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        n6i.a(cVar.a, new vb((byte) 5), null, null, null, new bq0(cVar, qjfVar, b3), this.c, this.d, new s24((c55) null, !z ? null : new a55(cVar, qjfVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    p65 p65Var = cVar.c;
                    byte[] bArr = fcdVar.public_key;
                    w42 w42Var = new w42(cVar, qjfVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        p65Var.getClass();
                        p = p65.p(bArr);
                    }
                    p65.i.execute(new je2(p65Var, p65Var.l(), p, true, (xjf) w42Var));
                    break;
                }
        }
    }

    public /* synthetic */ gu2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
