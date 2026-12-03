// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class do6 implements f87 {
    public f87[] a;

    @Override // f87
    public final f89 a(Class cls) {
        for (f87 f87Var : this.a) {
            if (f87Var.b(cls)) {
                return f87Var.a(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // f87
    public final boolean b(Class cls) {
        for (f87 f87Var : this.a) {
            if (f87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
