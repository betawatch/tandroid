// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ccc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tcc b;
    public final /* synthetic */ long c;

    public /* synthetic */ ccc(tcc tccVar, long j, byte b) {
        this.a = b;
        this.b = tccVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tcc tccVar = this.b;
        switch (b) {
            case 0:
                yt7.f(tccVar.currentAccount).k(yt7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) tccVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        k97 k97Var = (k97) arrayList.get(i);
                        if (k97Var == null || k97Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(tccVar.getMessagesStorage().e0(k97Var.f1(), k97.B0(k97Var.k)));
                        }
                    }
                    ul.e3(new rw6((Object) tccVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
