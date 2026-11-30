// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mp5 extends v2 {
    public final op5 d;

    public mp5(op5 op5Var, int i) {
        super(op5Var.size(), i);
        this.d = op5Var;
    }

    @Override // v2
    public final Object a(int i) {
        return this.d.get(i);
    }
}
