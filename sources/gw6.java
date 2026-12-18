// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gw6 implements fg7 {
    public fg7[] a;

    @Override // fg7
    public final wi9 a(Class cls) {
        for (fg7 fg7Var : this.a) {
            if (fg7Var.b(cls)) {
                return fg7Var.a(cls);
            }
        }
        nhc.i("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // fg7
    public final boolean b(Class cls) {
        for (fg7 fg7Var : this.a) {
            if (fg7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
