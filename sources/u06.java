// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u06 extends uz5 {
    public final /* synthetic */ d06 c;

    public u06(d06 d06Var) {
        this.c = d06Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        d06 d06Var = this.c;
        switch (d06Var.d) {
            case 0:
                g58 g58Var = ((np9) d06Var.e).e;
                nif.j(i, g58Var.c);
                return new f58(g58Var, i);
            default:
                g58 g58Var2 = ((np9) d06Var.e).e;
                nif.j(i, g58Var2.c);
                return g58Var2.a[i];
        }
    }

    @Override // pz5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
