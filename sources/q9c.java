// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class q9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;
    public final /* synthetic */ long c;

    public /* synthetic */ q9c(gac gacVar, long j, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                or7.f(gacVar.currentAccount).k(or7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) gacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        z77 z77Var = (z77) arrayList.get(i);
                        if (z77Var == null || z77Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(gacVar.getMessagesStorage().e0(z77Var.e1(), z77.B0(z77Var.k)));
                        }
                    }
                    gl.d3(new gv6((Object) gacVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
