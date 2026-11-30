// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class il6 implements k57 {
    public k57[] a;

    @Override // k57
    public final d59 a(Class cls) {
        for (k57 k57Var : this.a) {
            if (k57Var.b(cls)) {
                return k57Var.a(cls);
            }
        }
        n1d.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // k57
    public final boolean b(Class cls) {
        for (k57 k57Var : this.a) {
            if (k57Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
