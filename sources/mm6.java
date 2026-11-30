// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mm6 implements m67 {
    public m67[] a;

    @Override // m67
    public final j69 a(Class cls) {
        for (m67 m67Var : this.a) {
            if (m67Var.b(cls)) {
                return m67Var.a(cls);
            }
        }
        fhc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // m67
    public final boolean b(Class cls) {
        for (m67 m67Var : this.a) {
            if (m67Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
