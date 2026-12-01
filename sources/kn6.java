// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kn6 implements m77 {
    public m77[] a;

    @Override // m77
    public final l79 a(Class cls) {
        for (m77 m77Var : this.a) {
            if (m77Var.b(cls)) {
                return m77Var.a(cls);
            }
        }
        kic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // m77
    public final boolean b(Class cls) {
        for (m77 m77Var : this.a) {
            if (m77Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
