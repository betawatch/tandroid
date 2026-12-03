// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class co6 implements e87 {
    public e87[] a;

    @Override // e87
    public final e89 a(Class cls) {
        for (e87 e87Var : this.a) {
            if (e87Var.b(cls)) {
                return e87Var.a(cls);
            }
        }
        qkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // e87
    public final boolean b(Class cls) {
        for (e87 e87Var : this.a) {
            if (e87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
