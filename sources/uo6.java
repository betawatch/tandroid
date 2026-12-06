// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uo6 implements w87 {
    public w87[] a;

    @Override // w87
    public final x99 a(Class cls) {
        for (w87 w87Var : this.a) {
            if (w87Var.b(cls)) {
                return w87Var.a(cls);
            }
        }
        lec.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // w87
    public final boolean b(Class cls) {
        for (w87 w87Var : this.a) {
            if (w87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
