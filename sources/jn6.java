// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
