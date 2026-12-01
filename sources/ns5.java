// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ns5 extends pr5 {
    public final /* synthetic */ yr5 c;

    public ns5(yr5 yr5Var) {
        this.c = yr5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yr5 yr5Var = this.c;
        switch (yr5Var.d) {
            case 0:
                dv7 dv7Var = ((ie9) yr5Var.e).e;
                x1f.j(i, dv7Var.c);
                return new cv7(dv7Var, i);
            default:
                dv7 dv7Var2 = ((ie9) yr5Var.e).e;
                x1f.j(i, dv7Var2.c);
                return dv7Var2.a[i];
        }
    }

    @Override // jr5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
