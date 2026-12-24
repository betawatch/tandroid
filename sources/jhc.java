// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class jhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bic b;
    public final /* synthetic */ long c;

    public /* synthetic */ jhc(bic bicVar, long j, byte b) {
        this.a = b;
        this.b = bicVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bic bicVar = this.b;
        switch (b) {
            case 0:
                xw7.f(bicVar.currentAccount).k(xw7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) bicVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        fc7 fc7Var = (fc7) arrayList.get(i);
                        if (fc7Var == null || fc7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(bicVar.getMessagesStorage().e0(fc7Var.i1(), fc7.E0(fc7Var.k)));
                        }
                    }
                    bm.g3(new lz6((Object) bicVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
