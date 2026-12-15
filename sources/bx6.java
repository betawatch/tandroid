// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class bx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ bx6(my6 my6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                my6Var.getNotificationCenter().k(59, Long.valueOf(xa7.B0(((xa7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ro6 ro6Var = new ro6();
                    ro6 ro6Var2 = new ro6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            wl7.c((TLRPC.Message) arrayList.get(i), ro6Var, ro6Var2);
                        } catch (Exception e) {
                            my6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    my6Var.getMessagesStorage().M0(ro6Var, ro6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
