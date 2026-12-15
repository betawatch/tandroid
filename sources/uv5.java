// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uv5 extends wu5 {
    public final /* synthetic */ fv5 c;

    public uv5(fv5 fv5Var) {
        this.c = fv5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fv5 fv5Var = this.c;
        switch (fv5Var.d) {
            case 0:
                zy7 zy7Var = ((li9) fv5Var.e).e;
                a7f.j(i, zy7Var.c);
                return new yy7(zy7Var, i);
            default:
                zy7 zy7Var2 = ((li9) fv5Var.e).e;
                a7f.j(i, zy7Var2.c);
                return zy7Var2.a[i];
        }
    }

    @Override // qu5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
