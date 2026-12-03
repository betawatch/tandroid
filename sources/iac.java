// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class iac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yac b;
    public final /* synthetic */ long c;

    public /* synthetic */ iac(yac yacVar, long j, byte b) {
        this.a = b;
        this.b = yacVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yac yacVar = this.b;
        switch (b) {
            case 0:
                ds7.f(yacVar.currentAccount).k(ds7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) yacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        s87 s87Var = (s87) arrayList.get(i);
                        if (s87Var == null || s87Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(yacVar.getMessagesStorage().e0(s87Var.e1(), s87.B0(s87Var.k)));
                        }
                    }
                    ol.d3(new zv6((Object) yacVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
