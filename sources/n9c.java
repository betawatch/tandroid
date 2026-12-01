// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class n9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dac b;
    public final /* synthetic */ long c;

    public /* synthetic */ n9c(dac dacVar, long j, byte b) {
        this.a = b;
        this.b = dacVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                nr7.f(dacVar.currentAccount).k(nr7.O1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) dacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        a87 a87Var = (a87) arrayList.get(i);
                        if (a87Var == null || a87Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(dacVar.getMessagesStorage().e0(a87Var.e1(), a87.B0(a87Var.k)));
                        }
                    }
                    gl.d3(new hv6((Object) dacVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
