// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hfc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qec(hfc hfcVar, long j, byte b) {
        this.a = b;
        this.b = hfcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hfc hfcVar = this.b;
        switch (b) {
            case 0:
                rv7.f(hfcVar.currentAccount).k(rv7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) hfcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        ab7 ab7Var = (ab7) arrayList.get(i);
                        if (ab7Var == null || ab7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(hfcVar.getMessagesStorage().e0(ab7Var.f1(), ab7.B0(ab7Var.k)));
                        }
                    }
                    bm.f3(new iy6((Object) hfcVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
