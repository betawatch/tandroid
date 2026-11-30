// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class b7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7c b;
    public final /* synthetic */ long c;

    public /* synthetic */ b7c(r7c r7cVar, long j, byte b) {
        this.a = b;
        this.b = r7cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        r7c r7cVar = this.b;
        switch (b) {
            case 0:
                ep7.f(r7cVar.currentAccount).k(ep7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) r7cVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        y57 y57Var = (y57) arrayList.get(i);
                        if (y57Var == null || y57Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(r7cVar.getMessagesStorage().e0(y57Var.e1(), y57.B0(y57Var.k)));
                        }
                    }
                    gl.d3(new ht6((Object) r7cVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
