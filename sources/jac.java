// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class jac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zac b;
    public final /* synthetic */ long c;

    public /* synthetic */ jac(zac zacVar, long j, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zac zacVar = this.b;
        switch (b) {
            case 0:
                es7.f(zacVar.currentAccount).k(es7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) zacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        t87 t87Var = (t87) arrayList.get(i);
                        if (t87Var == null || t87Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(zacVar.getMessagesStorage().e0(t87Var.e1(), t87.B0(t87Var.k)));
                        }
                    }
                    ol.d3(new aw6((Object) zacVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
