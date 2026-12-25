// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hoc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yoc b;
    public final /* synthetic */ long c;

    public /* synthetic */ hoc(yoc yocVar, long j, byte b) {
        this.a = b;
        this.b = yocVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yoc yocVar = this.b;
        switch (b) {
            case 0:
                v28.f(yocVar.currentAccount).k(v28.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) yocVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        qh7 qh7Var = (qh7) arrayList.get(i);
                        if (qh7Var == null || qh7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(yocVar.getMessagesStorage().e0(qh7Var.i1(), qh7.E0(qh7Var.k)));
                        }
                    }
                    cn.g3(new z47((Object) yocVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
