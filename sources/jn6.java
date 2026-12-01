// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jn6 implements l77 {
    public l77[] a;

    @Override // l77
    public final n79 a(Class cls) {
        for (l77 l77Var : this.a) {
            if (l77Var.b(cls)) {
                return l77Var.a(cls);
            }
        }
        nic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // l77
    public final boolean b(Class cls) {
        for (l77 l77Var : this.a) {
            if (l77Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
