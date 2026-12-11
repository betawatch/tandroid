// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tt7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ ot7(tt7 tt7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = tt7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        tt7 tt7Var = this.b;
        switch (b) {
            case 0:
                if (!tt7Var.e(message, tt7.l(tt7Var.a))) {
                    tt7Var.b(message, new ot7(tt7Var, message, (byte) 3));
                    break;
                } else {
                    tt7Var.b.a(message);
                    break;
                }
            case 1:
                tt7Var.getClass();
                tt7Var.b(message, new ot7(tt7Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = tt7Var.i;
                HashSet hashSet = tt7Var.e;
                nr7 nr7Var = tt7Var.b;
                String l = tt7.l(tt7Var.a);
                if (!tt7Var.e(message, l)) {
                    String a = tt7.a(message, l);
                    if (tt7Var.m((String) tt7Var.c.get(tt7.g(message)), l) && !tt7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        nr7Var.a(message);
                        tt7Var.k = message.message.length() + tt7Var.k;
                        if (arrayList.size() < 20 && tt7Var.k < 32000) {
                            if (tt7Var.j == null) {
                                qa7 qa7Var = new qa7(tt7Var, (byte) 19);
                                tt7Var.j = qa7Var;
                                am.g3(qa7Var, 80L);
                                break;
                            }
                        } else {
                            qa7 qa7Var2 = tt7Var.j;
                            if (qa7Var2 != null) {
                                am.r(qa7Var2);
                            }
                            tt7Var.c();
                            break;
                        }
                    }
                } else {
                    nr7Var.a(message);
                    break;
                }
                break;
            default:
                tt7Var.b.a(message);
                break;
        }
    }
}
