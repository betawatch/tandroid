// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pr6 implements rb7 {
    public rb7[] a;

    @Override // rb7
    public final wd9 a(Class cls) {
        for (rb7 rb7Var : this.a) {
            if (rb7Var.b(cls)) {
                return rb7Var.a(cls);
            }
        }
        xhc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // rb7
    public final boolean b(Class cls) {
        for (rb7 rb7Var : this.a) {
            if (rb7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
