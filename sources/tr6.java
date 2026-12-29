// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tr6 implements pb7 {
    public pb7[] a;

    @Override // pb7
    public final dd9 a(Class cls) {
        for (pb7 pb7Var : this.a) {
            if (pb7Var.b(cls)) {
                return pb7Var.a(cls);
            }
        }
        xwf.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // pb7
    public final boolean b(Class cls) {
        for (pb7 pb7Var : this.a) {
            if (pb7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
