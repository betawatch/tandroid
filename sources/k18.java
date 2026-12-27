// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q18 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ k18(q18 q18Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = q18Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        q18 q18Var = this.b;
        switch (b) {
            case 0:
                if (!q18Var.e(message, q18.l(q18Var.a))) {
                    q18Var.b(message, new k18(q18Var, message, (byte) 3));
                    break;
                } else {
                    q18Var.b.a(message);
                    break;
                }
            case 1:
                q18Var.getClass();
                q18Var.b(message, new k18(q18Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = q18Var.i;
                HashSet hashSet = q18Var.e;
                lz7 lz7Var = q18Var.b;
                String l = q18.l(q18Var.a);
                if (!q18Var.e(message, l)) {
                    String a = q18.a(message, l);
                    if (q18Var.m((String) q18Var.c.get(q18.g(message)), l) && !q18Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        lz7Var.a(message);
                        q18Var.k = message.message.length() + q18Var.k;
                        if (arrayList.size() < 20 && q18Var.k < 32000) {
                            if (q18Var.j == null) {
                                o47 o47Var = new o47(q18Var, (byte) 28);
                                q18Var.j = o47Var;
                                an.i3(o47Var, 80L);
                                break;
                            }
                        } else {
                            o47 o47Var2 = q18Var.j;
                            if (o47Var2 != null) {
                                an.r(o47Var2);
                            }
                            q18Var.c();
                            break;
                        }
                    }
                } else {
                    lz7Var.a(message);
                    break;
                }
                break;
            default:
                q18Var.b.a(message);
                break;
        }
    }
}
