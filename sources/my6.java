// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class my6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ my6(zz6 zz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.getNotificationCenter().k(59, Long.valueOf(dc7.E0(((dc7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    sp6 sp6Var = new sp6();
                    sp6 sp6Var2 = new sp6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            cn7.c((TLRPC.Message) arrayList.get(i), sp6Var, sp6Var2);
                        } catch (Exception e) {
                            zz6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    zz6Var.getMessagesStorage().P0(sp6Var, sp6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
