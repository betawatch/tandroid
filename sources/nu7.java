// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ nu7(su7 su7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                if (!su7Var.e(message, su7.l(su7Var.a))) {
                    su7Var.b(message, new nu7(su7Var, message, (byte) 3));
                    break;
                } else {
                    su7Var.b.a(message);
                    break;
                }
            case 1:
                su7Var.getClass();
                su7Var.b(message, new nu7(su7Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = su7Var.i;
                HashSet hashSet = su7Var.e;
                ms7 ms7Var = su7Var.b;
                String l = su7.l(su7Var.a);
                if (!su7Var.e(message, l)) {
                    String a = su7.a(message, l);
                    if (su7Var.m((String) su7Var.c.get(su7.g(message)), l) && !su7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        ms7Var.a(message);
                        su7Var.k = message.message.length() + su7Var.k;
                        if (arrayList.size() < 20 && su7Var.k < 32000) {
                            if (su7Var.j == null) {
                                ca7 ca7Var = new ca7(su7Var, (byte) 20);
                                su7Var.j = ca7Var;
                                bm.g3(ca7Var, 80L);
                                break;
                            }
                        } else {
                            ca7 ca7Var2 = su7Var.j;
                            if (ca7Var2 != null) {
                                bm.r(ca7Var2);
                            }
                            su7Var.c();
                            break;
                        }
                    }
                } else {
                    ms7Var.a(message);
                    break;
                }
                break;
            default:
                su7Var.b.a(message);
                break;
        }
    }
}
