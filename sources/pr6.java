// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        gic.g("No factory is available for message type: ".concat(cls.getName()));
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
