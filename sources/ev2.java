// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ev2(jl3 jl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = jl3Var;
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
                if (n21.a) {
                    qe4.b("sync contacts by alert");
                }
                uv2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                jl3 jl3Var = (jl3) obj2;
                Activity activity = (Activity) obj;
                if (jl3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    jl3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        jl3Var.E0 = true;
                        if (!z || !gu7.z0(activity)) {
                            if (!z2 || !jl3Var.Z1 || !jl3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    jl3Var.J2(true);
                                    break;
                                } else if (activity instanceof ni0) {
                                    bf x = ((ni0) activity).x(R.raw.permission_request_folder, rf6.M0(2131746831, null));
                                    jl3Var.Y1 = x;
                                    jl3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                bf bfVar = sk.v(activity, new ki3(jl3Var, b2)).a;
                                jl3Var.Y1 = bfVar;
                                jl3Var.showDialog(bfVar);
                                break;
                            }
                        } else {
                            l6i.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new v62(new mw1(jl3Var, activity, (byte) 15), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                rjf rjfVar = (rjf) obj;
                c.V("getSecretPhrase: ready!");
                bcd bcdVar = (bcd) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(bcdVar.public_key)) {
                    if (!bcdVar.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        rjfVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        e6i.a(cVar.a, new vb((byte) 5), null, null, null, new eq0(cVar, rjfVar, b3), this.c, this.d, new k44((u65) null, !z ? null : new x65(cVar, rjfVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    l85 l85Var = cVar.c;
                    byte[] bArr = bcdVar.public_key;
                    j52 j52Var = new j52(cVar, rjfVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        l85Var.getClass();
                        p = l85.p(bArr);
                    }
                    l85.i.execute(new ef2(l85Var, l85Var.l(), p, true, (yjf) j52Var));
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
