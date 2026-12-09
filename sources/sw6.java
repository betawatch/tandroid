// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class sw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ sw6(dy6 dy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dy6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                dy6Var.getNotificationCenter().k(59, Long.valueOf(pa7.B0(((pa7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    wn6 wn6Var = new wn6();
                    wn6 wn6Var2 = new wn6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            ml7.c((TLRPC.Message) arrayList.get(i), wn6Var, wn6Var2);
                        } catch (Exception e) {
                            dy6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    dy6Var.getMessagesStorage().L0(wn6Var, wn6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
