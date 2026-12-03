// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class jac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zac b;
    public final /* synthetic */ long c;

    public /* synthetic */ jac(zac zacVar, long j, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zac zacVar = this.b;
        switch (b) {
            case 0:
                es7.f(zacVar.currentAccount).k(es7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) zacVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        u87 u87Var = (u87) arrayList.get(i);
                        if (u87Var == null || u87Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(zacVar.getMessagesStorage().e0(u87Var.f1(), u87.B0(u87Var.k)));
                        }
                    }
                    pl.e3(new bw6((Object) zacVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
