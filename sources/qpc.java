// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qpc(hqc hqcVar, long j, byte b) {
        this.a = b;
        this.b = hqcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hqc hqcVar = this.b;
        switch (b) {
            case 0:
                j38.f(hqcVar.currentAccount).k(j38.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) hqcVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        fi7 fi7Var = (fi7) arrayList.get(i);
                        if (fi7Var == null || fi7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(hqcVar.getMessagesStorage().e0(fi7Var.i1(), fi7.E0(fi7Var.k)));
                        }
                    }
                    cn.g3(new o57((Object) hqcVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
