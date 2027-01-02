// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class js6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ js6(ut6 ut6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.getNotificationCenter().k(59, Long.valueOf(n57.E0(((n57) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    xj6 xj6Var = new xj6();
                    xj6 xj6Var2 = new xj6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            hg7.c((a9c) arrayList.get(i), xj6Var, xj6Var2);
                        } catch (Exception e) {
                            ut6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    ut6Var.getMessagesStorage().P0(xj6Var, xj6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }
}
