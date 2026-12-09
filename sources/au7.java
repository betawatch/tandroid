// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ au7(fu7 fu7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = fu7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        fu7 fu7Var = this.b;
        switch (b) {
            case 0:
                if (!fu7Var.e(message, fu7.l(fu7Var.a))) {
                    fu7Var.b(message, new au7(fu7Var, message, (byte) 3));
                    break;
                } else {
                    fu7Var.b.a(message);
                    break;
                }
            case 1:
                fu7Var.getClass();
                fu7Var.b(message, new au7(fu7Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = fu7Var.i;
                HashSet hashSet = fu7Var.e;
                as7 as7Var = fu7Var.b;
                String l = fu7.l(fu7Var.a);
                if (!fu7Var.e(message, l)) {
                    String a = fu7.a(message, l);
                    if (fu7Var.m((String) fu7Var.c.get(fu7.g(message)), l) && !fu7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        as7Var.a(message);
                        fu7Var.k = message.message.length() + fu7Var.k;
                        if (arrayList.size() < 20 && fu7Var.k < 32000) {
                            if (fu7Var.j == null) {
                                o97 o97Var = new o97(fu7Var, (byte) 21);
                                fu7Var.j = o97Var;
                                bm.g3(o97Var, 80L);
                                break;
                            }
                        } else {
                            o97 o97Var2 = fu7Var.j;
                            if (o97Var2 != null) {
                                bm.r(o97Var2);
                            }
                            fu7Var.c();
                            break;
                        }
                    }
                } else {
                    as7Var.a(message);
                    break;
                }
                break;
            default:
                fu7Var.b.a(message);
                break;
        }
    }
}
