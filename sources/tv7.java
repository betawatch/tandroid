// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ tv7(yv7 yv7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = yv7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
                if (!yv7Var.e(message, yv7.l(yv7Var.a))) {
                    yv7Var.b(message, new tv7(yv7Var, message, (byte) 3));
                    break;
                } else {
                    yv7Var.b.a(message);
                    break;
                }
            case 1:
                yv7Var.getClass();
                yv7Var.b(message, new tv7(yv7Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = yv7Var.i;
                HashSet hashSet = yv7Var.e;
                rt7 rt7Var = yv7Var.b;
                String l = yv7.l(yv7Var.a);
                if (!yv7Var.e(message, l)) {
                    String a = yv7.a(message, l);
                    if (yv7Var.m((String) yv7Var.c.get(yv7.g(message)), l) && !yv7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        rt7Var.a(message);
                        yv7Var.k = message.message.length() + yv7Var.k;
                        if (arrayList.size() < 20 && yv7Var.k < 32000) {
                            if (yv7Var.j == null) {
                                hb7 hb7Var = new hb7(yv7Var, (byte) 20);
                                yv7Var.j = hb7Var;
                                bm.h3(hb7Var, 80L);
                                break;
                            }
                        } else {
                            hb7 hb7Var2 = yv7Var.j;
                            if (hb7Var2 != null) {
                                bm.r(hb7Var2);
                            }
                            yv7Var.c();
                            break;
                        }
                    }
                } else {
                    rt7Var.a(message);
                    break;
                }
                break;
            default:
                yv7Var.b.a(message);
                break;
        }
    }
}
