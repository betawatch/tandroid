// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
