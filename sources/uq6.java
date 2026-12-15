// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uq6 implements ja7 {
    public ja7[] a;

    @Override // ja7
    public final ub9 a(Class cls) {
        for (ja7 ja7Var : this.a) {
            if (ja7Var.b(cls)) {
                return ja7Var.a(cls);
            }
        }
        gfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ja7
    public final boolean b(Class cls) {
        for (ja7 ja7Var : this.a) {
            if (ja7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
