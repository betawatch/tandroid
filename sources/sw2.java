// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sw2(zm3 zm3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = zm3Var;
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
                hx2 hx2Var = (hx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (y21.a) {
                    tg4.b("sync contacts by alert");
                }
                hx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                zm3 zm3Var = (zm3) obj2;
                Activity activity = (Activity) obj;
                if (zm3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    zm3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        zm3Var.E0 = true;
                        if (!z || !ix7.A0(activity)) {
                            if (!z2 || !zm3Var.Z1 || !zm3Var.getUserConfig().Y || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    zm3Var.J2(true);
                                    break;
                                } else if (activity instanceof ti0) {
                                    ze x = ((ti0) activity).x(R.raw.permission_request_folder, ki6.M0(2131746864, null));
                                    zm3Var.Y1 = x;
                                    zm3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                ze zeVar = qk.v(activity, new ak3(zm3Var, b2)).a;
                                zm3Var.Y1 = zeVar;
                                zm3Var.showDialog(zeVar);
                                break;
                            }
                        } else {
                            nuh.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new z72(new av1(zm3Var, activity, (byte) 16), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                w7f w7fVar = (w7f) obj;
                c.V("getSecretPhrase: ready!");
                b2d b2dVar = (b2d) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(b2dVar.public_key)) {
                    if (!b2dVar.backup_enabled) {
                        c.o("getSecretPhrase: no server backup!");
                        w7fVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.V("getSecretPhrase: exportSecretPhrase through password request");
                        ba8.a(cVar.a, new tb((byte) 5), null, null, null, new mq0(cVar, w7fVar, b3), this.c, this.d, new h64((r45) null, !z ? null : new q95(cVar, w7fVar)));
                        break;
                    }
                } else {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    db5 db5Var = cVar.c;
                    byte[] bArr = b2dVar.public_key;
                    m62 m62Var = new m62(cVar, w7fVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        db5Var.getClass();
                        p = db5.p(bArr);
                    }
                    db5.i.execute(new kg2(db5Var, db5Var.l(), p, true, (d8f) m62Var));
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
