// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ fx6(qy6 qy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qy6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                qy6Var.getNotificationCenter().k(59, Long.valueOf(bb7.B0(((bb7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    uo6 uo6Var = new uo6();
                    uo6 uo6Var2 = new uo6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            am7.c((TLRPC.Message) arrayList.get(i), uo6Var, uo6Var2);
                        } catch (Exception e) {
                            qy6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    qy6Var.getMessagesStorage().N0(uo6Var, uo6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }
}
