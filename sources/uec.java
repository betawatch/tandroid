// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class uec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;
    public final /* synthetic */ long c;

    public /* synthetic */ uec(lfc lfcVar, long j, byte b) {
        this.a = b;
        this.b = lfcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                uv7.f(lfcVar.currentAccount).k(uv7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) lfcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        db7 db7Var = (db7) arrayList.get(i);
                        if (db7Var == null || db7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(lfcVar.getMessagesStorage().e0(db7Var.f1(), db7.B0(db7Var.k)));
                        }
                    }
                    bm.f3(new ly6((Object) lfcVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
