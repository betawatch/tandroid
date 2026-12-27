// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r16 extends r06 {
    public final /* synthetic */ a16 c;

    public r16(a16 a16Var) {
        this.c = a16Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a16 a16Var = this.c;
        switch (a16Var.d) {
            case 0:
                c68 c68Var = ((aq9) a16Var.e).e;
                v2h.j(i, c68Var.c);
                return new b68(c68Var, i);
            default:
                c68 c68Var2 = ((aq9) a16Var.e).e;
                v2h.j(i, c68Var2.c);
                return c68Var2.a[i];
        }
    }

    @Override // m06
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
