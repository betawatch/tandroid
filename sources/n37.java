// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class n37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ n37(c57 c57Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57Var.getNotificationCenter().k(59, Long.valueOf(hh7.E0(((hh7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    dv6 dv6Var = new dv6();
                    dv6 dv6Var2 = new dv6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            ms7.c((TLRPC.Message) arrayList.get(i), dv6Var, dv6Var2);
                        } catch (Exception e) {
                            c57Var.getMessagesStorage().p(e, true);
                        }
                    }
                    c57Var.getMessagesStorage().O0(dv6Var, dv6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
        }
    }
}
