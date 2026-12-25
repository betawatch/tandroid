// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ox6 implements ch7 {
    public ch7[] a;

    @Override // ch7
    public final qj9 a(Class cls) {
        for (ch7 ch7Var : this.a) {
            if (ch7Var.b(cls)) {
                return ch7Var.a(cls);
            }
        }
        bid.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ch7
    public final boolean b(Class cls) {
        for (ch7 ch7Var : this.a) {
            if (ch7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
