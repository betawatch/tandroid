// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class gx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ gx6(sy6 sy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.getNotificationCenter().k(59, Long.valueOf(xa7.E0(((xa7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    xo6 xo6Var = new xo6();
                    xo6 xo6Var2 = new xo6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            xl7.c((TLRPC.Message) arrayList.get(i), xo6Var, xo6Var2);
                        } catch (Exception e) {
                            sy6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    sy6Var.getMessagesStorage().O0(xo6Var, xo6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
