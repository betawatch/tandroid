// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class knc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boc b;
    public final /* synthetic */ long c;

    public /* synthetic */ knc(boc bocVar, long j, byte b) {
        this.a = b;
        this.b = bocVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        boc bocVar = this.b;
        switch (b) {
            case 0:
                v18.f(bocVar.currentAccount).k(v18.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) bocVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        ug7 ug7Var = (ug7) arrayList.get(i);
                        if (ug7Var == null || ug7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(bocVar.getMessagesStorage().e0(ug7Var.f1(), ug7.B0(ug7Var.k)));
                        }
                    }
                    cm.f3(new e47((Object) bocVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
