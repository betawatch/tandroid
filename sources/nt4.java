// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nt4 implements mt4 {
    public final int a;
    public final /* synthetic */ pt4 b;

    public nt4(pt4 pt4Var, int i) {
        this.b = pt4Var;
        this.a = i;
    }

    @Override // mt4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        pt4 pt4Var = this.b;
        ks4 ks4Var = pt4Var.z;
        int i = this.a;
        if (ks4Var == null || i >= 0 || !ks4Var.l().T(-1, 0)) {
            return pt4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
