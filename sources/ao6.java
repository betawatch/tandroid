// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ao6 implements n77 {
    public n77[] a;

    @Override // n77
    public final v79 a(Class cls) {
        for (n77 n77Var : this.a) {
            if (n77Var.b(cls)) {
                return n77Var.a(cls);
            }
        }
        w7g.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // n77
    public final boolean b(Class cls) {
        for (n77 n77Var : this.a) {
            if (n77Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
