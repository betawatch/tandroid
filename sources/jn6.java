// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
