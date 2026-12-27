// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kx6 implements hh7 {
    public hh7[] a;

    @Override // hh7
    public final lk9 a(Class cls) {
        for (hh7 hh7Var : this.a) {
            if (hh7Var.b(cls)) {
                return hh7Var.a(cls);
            }
        }
        y5f.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // hh7
    public final boolean b(Class cls) {
        for (hh7 hh7Var : this.a) {
            if (hh7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
