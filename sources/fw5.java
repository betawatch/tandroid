// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fw5 extends fv5 {
    public final /* synthetic */ ov5 c;

    public fw5(ov5 ov5Var) {
        this.c = ov5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ov5 ov5Var = this.c;
        switch (ov5Var.d) {
            case 0:
                p08 p08Var = ((mj9) ov5Var.e).e;
                wyh.j(i, p08Var.c);
                return new o08(p08Var, i);
            default:
                p08 p08Var2 = ((mj9) ov5Var.e).e;
                wyh.j(i, p08Var2.c);
                return p08Var2.a[i];
        }
    }

    @Override // av5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
