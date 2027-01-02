// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class obf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fcf b;
    public final /* synthetic */ long c;

    public /* synthetic */ obf(fcf fcfVar, long j, byte b) {
        this.a = b;
        this.b = fcfVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        fcf fcfVar = this.b;
        switch (b) {
            case 0:
                jq7.f(fcfVar.currentAccount).k(jq7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) fcfVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        n57 n57Var = (n57) arrayList.get(i);
                        if (n57Var == null || n57Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(fcfVar.getMessagesStorage().g0(n57Var.j1(), n57.E0(n57Var.k)));
                        }
                    }
                    pm.h3(new ar6((Object) fcfVar, (Object) arrayList2, (Object) arrayList, (byte) 6));
                    break;
                }
                break;
        }
    }
}
