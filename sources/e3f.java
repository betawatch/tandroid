// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class e3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3f b;
    public final /* synthetic */ long c;

    public /* synthetic */ e3f(x3f x3fVar, long j, byte b) {
        this.a = b;
        this.b = x3fVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        x3f x3fVar = this.b;
        switch (b) {
            case 0:
                ex7.f(x3fVar.currentAccount).k(ex7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) x3fVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        dc7 dc7Var = (dc7) arrayList.get(i);
                        if (dc7Var == null || dc7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(x3fVar.getMessagesStorage().g0(dc7Var.j1(), dc7.E0(dc7Var.k)));
                        }
                    }
                    nm.h3(new qz6((Object) x3fVar, (Object) arrayList2, (Object) arrayList, (byte) 6));
                    break;
                }
                break;
        }
    }
}
