// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class lbf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ecf b;
    public final /* synthetic */ long c;

    public /* synthetic */ lbf(ecf ecfVar, long j, byte b) {
        this.a = b;
        this.b = ecfVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ecf ecfVar = this.b;
        switch (b) {
            case 0:
                ws7.f(ecfVar.currentAccount).k(ws7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) ecfVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        z77 z77Var = (z77) arrayList.get(i);
                        if (z77Var == null || z77Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(ecfVar.getMessagesStorage().g0(z77Var.j1(), z77.E0(z77Var.k)));
                        }
                    }
                    pm.h3(new ft6((Object) ecfVar, (Object) arrayList2, (Object) arrayList, (byte) 6));
                    break;
                }
                break;
        }
    }
}
