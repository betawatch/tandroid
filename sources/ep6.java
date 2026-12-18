// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ep6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp6 b;
    public final /* synthetic */ ip6 c;

    public /* synthetic */ ep6(jp6 jp6Var, ip6 ip6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
        this.c = ip6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ip6 ip6Var = this.c;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = jp6Var.M;
                arrayList.remove(ip6Var);
                jp6Var.N.l(ip6Var.a);
                if (arrayList.isEmpty()) {
                    jp6.s();
                }
                v18.e().k(v18.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = jp6Var.M;
                arrayList2.remove(ip6Var);
                jp6Var.N.l(ip6Var.a);
                if (arrayList2.isEmpty()) {
                    jp6.s();
                }
                v18.e().k(v18.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = jp6Var.M;
                arrayList3.remove(ip6Var);
                jp6Var.N.l(ip6Var.a);
                if (arrayList3.isEmpty()) {
                    jp6.s();
                }
                v18.e().k(v18.I4, new Object[0]);
                break;
        }
    }
}
