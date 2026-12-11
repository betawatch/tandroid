// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class qcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qcc(hdc hdcVar, long j, byte b) {
        this.a = b;
        this.b = hdcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hdc hdcVar = this.b;
        switch (b) {
            case 0:
                ru7.f(hdcVar.currentAccount).k(ru7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) hdcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        ca7 ca7Var = (ca7) arrayList.get(i);
                        if (ca7Var == null || ca7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(hdcVar.getMessagesStorage().e0(ca7Var.f1(), ca7.B0(ca7Var.k)));
                        }
                    }
                    am.f3(new kx6((Object) hdcVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
