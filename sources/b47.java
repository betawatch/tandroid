// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class b47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ b47(q57 q57Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57Var.getNotificationCenter().k(59, Long.valueOf(vh7.E0(((vh7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    fv6 fv6Var = new fv6();
                    fv6 fv6Var2 = new fv6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            at7.c((TLRPC.Message) arrayList.get(i), fv6Var, fv6Var2);
                        } catch (Exception e) {
                            q57Var.getMessagesStorage().p(e, true);
                        }
                    }
                    q57Var.getMessagesStorage().O0(fv6Var, fv6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
