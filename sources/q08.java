// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v08 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ q08(v08 v08Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = v08Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        v08 v08Var = this.b;
        switch (b) {
            case 0:
                if (!v08Var.e(message, v08.l(v08Var.a))) {
                    v08Var.b(message, new q08(v08Var, message, (byte) 3));
                    break;
                } else {
                    v08Var.b.a(message);
                    break;
                }
            case 1:
                v08Var.getClass();
                v08Var.b(message, new q08(v08Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = v08Var.i;
                HashSet hashSet = v08Var.e;
                ry7 ry7Var = v08Var.b;
                String l = v08.l(v08Var.a);
                if (!v08Var.e(message, l)) {
                    String a = v08.a(message, l);
                    if (v08Var.m((String) v08Var.c.get(v08.g(message)), l) && !v08Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        ry7Var.a(message);
                        v08Var.k = message.message.length() + v08Var.k;
                        if (arrayList.size() < 20 && v08Var.k < 32000) {
                            if (v08Var.j == null) {
                                vf7 vf7Var = new vf7(v08Var, (byte) 22);
                                v08Var.j = vf7Var;
                                cm.g3(vf7Var, 80L);
                                break;
                            }
                        } else {
                            vf7 vf7Var2 = v08Var.j;
                            if (vf7Var2 != null) {
                                cm.r(vf7Var2);
                            }
                            v08Var.c();
                            break;
                        }
                    }
                } else {
                    ry7Var.a(message);
                    break;
                }
                break;
            default:
                v08Var.b.a(message);
                break;
        }
    }
}
