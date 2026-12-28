// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ tu7(zu7 zu7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = zu7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                if (!zu7Var.e(message, zu7.l(zu7Var.a))) {
                    zu7Var.b(message, new tu7(zu7Var, message, (byte) 3));
                    break;
                } else {
                    zu7Var.b.a(message);
                    break;
                }
            case 1:
                zu7Var.getClass();
                zu7Var.b(message, new tu7(zu7Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = zu7Var.i;
                HashSet hashSet = zu7Var.e;
                ts7 ts7Var = zu7Var.b;
                String l = zu7.l(zu7Var.a);
                if (!zu7Var.e(message, l)) {
                    String a = zu7.a(message, l);
                    if (zu7Var.m((String) zu7Var.c.get(zu7.g(message)), l) && !zu7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        ts7Var.a(message);
                        zu7Var.k = message.message.length() + zu7Var.k;
                        if (arrayList.size() < 20 && zu7Var.k < 32000) {
                            if (zu7Var.j == null) {
                                su7 su7Var = new su7(zu7Var, (byte) 0);
                                zu7Var.j = su7Var;
                                nm.i3(su7Var, 80L);
                                break;
                            }
                        } else {
                            su7 su7Var2 = zu7Var.j;
                            if (su7Var2 != null) {
                                nm.r(su7Var2);
                            }
                            zu7Var.c();
                            break;
                        }
                    }
                } else {
                    ts7Var.a(message);
                    break;
                }
                break;
            default:
                zu7Var.b.a(message);
                break;
        }
    }
}
