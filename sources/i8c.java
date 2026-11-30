// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8c b;
    public final /* synthetic */ long c;

    public /* synthetic */ i8c(y8c y8cVar, long j, byte b) {
        this.a = b;
        this.b = y8cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        y8c y8cVar = this.b;
        switch (b) {
            case 0:
                lq7.f(y8cVar.currentAccount).k(lq7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) y8cVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        a77 a77Var = (a77) arrayList.get(i);
                        if (a77Var == null || a77Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(y8cVar.getMessagesStorage().e0(a77Var.e1(), a77.B0(a77Var.k)));
                        }
                    }
                    hl.d3(new ju6((Object) y8cVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
