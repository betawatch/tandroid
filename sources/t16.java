// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t16 extends t06 {
    public final /* synthetic */ c16 c;

    public t16(c16 c16Var) {
        this.c = c16Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        c16 c16Var = this.c;
        switch (c16Var.d) {
            case 0:
                q68 q68Var = ((zq9) c16Var.e).e;
                i4h.j(i, q68Var.c);
                return new p68(q68Var, i);
            default:
                q68 q68Var2 = ((zq9) c16Var.e).e;
                i4h.j(i, q68Var2.c);
                return q68Var2.a[i];
        }
    }

    @Override // o06
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
