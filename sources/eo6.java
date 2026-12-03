// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
