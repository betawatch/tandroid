// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class it5 extends ks5 {
    public final /* synthetic */ ts5 c;

    public it5(ts5 ts5Var) {
        this.c = ts5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ts5 ts5Var = this.c;
        switch (ts5Var.d) {
            case 0:
                uv7 uv7Var = ((ze9) ts5Var.e).e;
                v2f.j(i, uv7Var.c);
                return new tv7(uv7Var, i);
            default:
                uv7 uv7Var2 = ((ze9) ts5Var.e).e;
                v2f.j(i, uv7Var2.c);
                return uv7Var2.a[i];
        }
    }

    @Override // es5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
