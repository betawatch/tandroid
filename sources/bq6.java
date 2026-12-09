// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bq6 implements ba7 {
    public ba7[] a;

    @Override // ba7
    public final cb9 a(Class cls) {
        for (ba7 ba7Var : this.a) {
            if (ba7Var.b(cls)) {
                return ba7Var.a(cls);
            }
        }
        ffc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ba7
    public final boolean b(Class cls) {
        for (ba7 ba7Var : this.a) {
            if (ba7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
