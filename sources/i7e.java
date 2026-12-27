// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class i7e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7e b;
    public final /* synthetic */ long c;

    public /* synthetic */ i7e(z7e z7eVar, long j, byte b) {
        this.a = b;
        this.b = z7eVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        z7e z7eVar = this.b;
        switch (b) {
            case 0:
                q28.f(z7eVar.currentAccount).k(q28.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) z7eVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hh7 hh7Var = (hh7) arrayList.get(i);
                        if (hh7Var == null || hh7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(z7eVar.getMessagesStorage().f0(hh7Var.i1(), hh7.E0(hh7Var.k)));
                        }
                    }
                    an.h3(new t47((Object) z7eVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
