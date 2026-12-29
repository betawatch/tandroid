// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ aw7(fw7 fw7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = fw7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        TLRPC.Message message = this.c;
        fw7 fw7Var = this.b;
        switch (b) {
            case 0:
                if (!fw7Var.e(message, fw7.l(fw7Var.a))) {
                    fw7Var.b(message, new aw7(fw7Var, message, (byte) 3));
                    break;
                } else {
                    fw7Var.b.a(message);
                    break;
                }
            case 1:
                fw7Var.getClass();
                fw7Var.b(message, new aw7(fw7Var, message, b2));
                break;
            case 2:
                ArrayList arrayList = fw7Var.i;
                HashSet hashSet = fw7Var.e;
                yt7 yt7Var = fw7Var.b;
                String l = fw7.l(fw7Var.a);
                if (!fw7Var.e(message, l)) {
                    String a = fw7.a(message, l);
                    if (fw7Var.m((String) fw7Var.c.get(fw7.g(message)), l) && !fw7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        yt7Var.a(message);
                        fw7Var.k = message.message.length() + fw7Var.k;
                        if (arrayList.size() < 20 && fw7Var.k < 32000) {
                            if (fw7Var.j == null) {
                                kv7 kv7Var = new kv7(fw7Var, (byte) 2);
                                fw7Var.j = kv7Var;
                                nm.i3(kv7Var, 80L);
                                break;
                            }
                        } else {
                            kv7 kv7Var2 = fw7Var.j;
                            if (kv7Var2 != null) {
                                nm.r(kv7Var2);
                            }
                            fw7Var.c();
                            break;
                        }
                    }
                } else {
                    yt7Var.a(message);
                    break;
                }
                break;
            default:
                fw7Var.b.a(message);
                break;
        }
    }
}
