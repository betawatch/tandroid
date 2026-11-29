// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dm6 implements e67 {
    public e67[] a;

    @Override // e67
    public final k59 a(Class cls) {
        for (e67 e67Var : this.a) {
            if (e67Var.b(cls)) {
                return e67Var.a(cls);
            }
        }
        xjc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // e67
    public final boolean b(Class cls) {
        for (e67 e67Var : this.a) {
            if (e67Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
