// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class l7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b8c b;
    public final /* synthetic */ long c;

    public /* synthetic */ l7c(b8c b8cVar, long j, byte b) {
        this.a = b;
        this.b = b8cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        b8c b8cVar = this.b;
        switch (b) {
            case 0:
                op7.f(b8cVar.currentAccount).k(op7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) b8cVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        s67 s67Var = (s67) arrayList.get(i);
                        if (s67Var == null || s67Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(b8cVar.getMessagesStorage().e0(s67Var.e1(), s67.B0(s67Var.k)));
                        }
                    }
                    hm.c3(new bu6((Object) b8cVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
