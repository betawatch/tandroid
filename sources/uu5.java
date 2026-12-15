// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uu5 extends v2 {
    public final wu5 d;

    public uu5(wu5 wu5Var, int i) {
        super(wu5Var.size(), i);
        this.d = wu5Var;
    }

    @Override // v2
    public final Object a(int i) {
        return this.d.get(i);
    }
}
