// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l74 extends xq {
    public final /* synthetic */ i94 c;

    public l74(i94 i94Var) {
        this.c = i94Var;
    }

    @Override // xq
    public final int i(int i) {
        i94 i94Var = this.c;
        t74 t74Var = i94Var.V;
        k74 k74Var = i94Var.U;
        un9 adapter = i94Var.T.getAdapter();
        i84 i84Var = i94Var.W;
        if (adapter == i84Var) {
            int d = i84Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return k74Var.J;
            }
        } else if ((i94Var.h0 && i == 0) || i == t74Var.d || i == t74Var.c || i == t74Var.f || t74Var.r.indexOfKey(i) >= 0 || t74Var.w.indexOfKey(i) >= 0) {
            return k74Var.J;
        }
        return 1;
    }
}
