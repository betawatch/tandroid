// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class by4 implements ay4 {
    public final int a;
    public final /* synthetic */ dy4 b;

    public by4(dy4 dy4Var, int i) {
        this.b = dy4Var;
        this.a = i;
    }

    @Override // ay4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        dy4 dy4Var = this.b;
        ax4 ax4Var = dy4Var.z;
        int i = this.a;
        if (ax4Var == null || i >= 0 || !ax4Var.l().T(-1, 0)) {
            return dy4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
