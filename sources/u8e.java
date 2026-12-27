// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class u8e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9e b;
    public final /* synthetic */ long c;

    public /* synthetic */ u8e(l9e l9eVar, long j, byte b) {
        this.a = b;
        this.b = l9eVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        l9e l9eVar = this.b;
        switch (b) {
            case 0:
                e38.f(l9eVar.currentAccount).k(e38.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) l9eVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        vh7 vh7Var = (vh7) arrayList.get(i);
                        if (vh7Var == null || vh7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(l9eVar.getMessagesStorage().f0(vh7Var.i1(), vh7.E0(vh7Var.k)));
                        }
                    }
                    an.h3(new h57((Object) l9eVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
