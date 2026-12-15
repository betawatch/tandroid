// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ ou7(tu7 tu7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = tu7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        tu7 tu7Var = this.b;
        switch (b) {
            case 0:
                if (!tu7Var.e(message, tu7.l(tu7Var.a))) {
                    tu7Var.b(message, new ou7(tu7Var, message, (byte) 3));
                    break;
                } else {
                    tu7Var.b.a(message);
                    break;
                }
            case 1:
                tu7Var.getClass();
                tu7Var.b(message, new ou7(tu7Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = tu7Var.i;
                HashSet hashSet = tu7Var.e;
                ns7 ns7Var = tu7Var.b;
                String l = tu7.l(tu7Var.a);
                if (!tu7Var.e(message, l)) {
                    String a = tu7.a(message, l);
                    if (tu7Var.m((String) tu7Var.c.get(tu7.g(message)), l) && !tu7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        ns7Var.a(message);
                        tu7Var.k = message.message.length() + tu7Var.k;
                        if (arrayList.size() < 20 && tu7Var.k < 32000) {
                            if (tu7Var.j == null) {
                                da7 da7Var = new da7(tu7Var, (byte) 20);
                                tu7Var.j = da7Var;
                                bm.g3(da7Var, 80L);
                                break;
                            }
                        } else {
                            da7 da7Var2 = tu7Var.j;
                            if (da7Var2 != null) {
                                bm.r(da7Var2);
                            }
                            tu7Var.c();
                            break;
                        }
                    }
                } else {
                    ns7Var.a(message);
                    break;
                }
                break;
            default:
                tu7Var.b.a(message);
                break;
        }
    }
}
