// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class jec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ afc b;
    public final /* synthetic */ long c;

    public /* synthetic */ jec(afc afcVar, long j, byte b) {
        this.a = b;
        this.b = afcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        afc afcVar = this.b;
        switch (b) {
            case 0:
                ov7.f(afcVar.currentAccount).k(ov7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) afcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        xa7 xa7Var = (xa7) arrayList.get(i);
                        if (xa7Var == null || xa7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(afcVar.getMessagesStorage().e0(xa7Var.f1(), xa7.B0(xa7Var.k)));
                        }
                    }
                    bm.f3(new fy6((Object) afcVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
