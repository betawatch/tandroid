// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ix6 implements tg7 {
    public tg7[] a;

    @Override // tg7
    public final lj9 a(Class cls) {
        for (tg7 tg7Var : this.a) {
            if (tg7Var.b(cls)) {
                return tg7Var.a(cls);
            }
        }
        j4f.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // tg7
    public final boolean b(Class cls) {
        for (tg7 tg7Var : this.a) {
            if (tg7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
