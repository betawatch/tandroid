// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oo6 implements q87 {
    public q87[] a;

    @Override // q87
    public final o99 a(Class cls) {
        for (q87 q87Var : this.a) {
            if (q87Var.b(cls)) {
                return q87Var.a(cls);
            }
        }
        ucc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // q87
    public final boolean b(Class cls) {
        for (q87 q87Var : this.a) {
            if (q87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
