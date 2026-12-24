// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aic b;
    public final /* synthetic */ long c;

    public /* synthetic */ jhc(aic aicVar, long j, byte b) {
        this.a = b;
        this.b = aicVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        aic aicVar = this.b;
        switch (b) {
            case 0:
                xw7.f(aicVar.currentAccount).k(xw7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) aicVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        fc7 fc7Var = (fc7) arrayList.get(i);
                        if (fc7Var == null || fc7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(aicVar.getMessagesStorage().e0(fc7Var.i1(), fc7.E0(fc7Var.k)));
                        }
                    }
                    bm.g3(new lz6((Object) aicVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
