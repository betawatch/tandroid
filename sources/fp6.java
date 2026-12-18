// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ fp6(jp6 jp6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = jp6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = jp6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ip6 ip6Var = (ip6) arrayList2.get(i);
                    jp6Var.a.k(ip6Var.a, ip6Var);
                }
                cm.f3(new fp6(jp6Var, arrayList, (byte) 1));
                break;
            default:
                jp6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ip6 ip6Var2 = (ip6) arrayList.get(i2);
                    jp6Var.N.k(ip6Var2.a, ip6Var2);
                }
                jp6.q();
                v18.e().k(v18.I4, new Object[0]);
                break;
        }
    }
}
