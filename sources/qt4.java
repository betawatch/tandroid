// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qt4 implements pt4 {
    public final int a;
    public final /* synthetic */ st4 b;

    public qt4(st4 st4Var, int i) {
        this.b = st4Var;
        this.a = i;
    }

    @Override // pt4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        st4 st4Var = this.b;
        os4 os4Var = st4Var.z;
        int i = this.a;
        if (os4Var == null || i >= 0 || !os4Var.l().T(-1, 0)) {
            return st4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
