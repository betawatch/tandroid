// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b26 extends b16 {
    public final /* synthetic */ k16 c;

    public b26(k16 k16Var) {
        this.c = k16Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        k16 k16Var = this.c;
        switch (k16Var.d) {
            case 0:
                v68 v68Var = ((fr9) k16Var.e).e;
                alf.j(i, v68Var.c);
                return new u68(v68Var, i);
            default:
                v68 v68Var2 = ((fr9) k16Var.e).e;
                alf.j(i, v68Var2.c);
                return v68Var2.a[i];
        }
    }

    @Override // w06
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
