// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jfc b;
    public final /* synthetic */ long c;

    public /* synthetic */ sec(jfc jfcVar, long j, byte b) {
        this.a = b;
        this.b = jfcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        jfc jfcVar = this.b;
        switch (b) {
            case 0:
                sv7.f(jfcVar.currentAccount).k(sv7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) jfcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        bb7 bb7Var = (bb7) arrayList.get(i);
                        if (bb7Var == null || bb7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(jfcVar.getMessagesStorage().e0(bb7Var.f1(), bb7.B0(bb7Var.k)));
                        }
                    }
                    bm.f3(new jy6((Object) jfcVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
