// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mq5 extends op5 {
    public final /* synthetic */ xp5 c;

    public mq5(xp5 xp5Var) {
        this.c = xp5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xp5 xp5Var = this.c;
        switch (xp5Var.d) {
            case 0:
                rs7 rs7Var = ((xb9) xp5Var.e).e;
                yye.j(i, rs7Var.c);
                return new qs7(rs7Var, i);
            default:
                rs7 rs7Var2 = ((xb9) xp5Var.e).e;
                yye.j(i, rs7Var2.c);
                return rs7Var2.a[i];
        }
    }

    @Override // ip5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
