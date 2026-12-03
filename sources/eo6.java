// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class eo6 implements g87 {
    public g87[] a;

    @Override // g87
    public final f89 a(Class cls) {
        for (g87 g87Var : this.a) {
            if (g87Var.b(cls)) {
                return g87Var.a(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // g87
    public final boolean b(Class cls) {
        for (g87 g87Var : this.a) {
            if (g87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
