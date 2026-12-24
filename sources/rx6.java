// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rx6 implements rh7 {
    public rh7[] a;

    @Override // rh7
    public final rk9 a(Class cls) {
        for (rh7 rh7Var : this.a) {
            if (rh7Var.b(cls)) {
                return rh7Var.a(cls);
            }
        }
        yid.d("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // rh7
    public final boolean b(Class cls) {
        for (rh7 rh7Var : this.a) {
            if (rh7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
