// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class cu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ cu6(nv6 nv6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                nv6Var.getNotificationCenter().k(57, Long.valueOf(z77.B0(((z77) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    fl6 fl6Var = new fl6();
                    fl6 fl6Var2 = new fl6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            vi7.c((TLRPC.Message) arrayList.get(i), fl6Var, fl6Var2);
                        } catch (Exception e) {
                            nv6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    nv6Var.getMessagesStorage().K0(fl6Var, fl6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}
