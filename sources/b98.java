// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b98 implements vc9 {
    public static final tr7 c = new tr7(14);
    public static final lu2 d = new lu2(6);
    public aj3 a;
    public volatile vc9 b;

    public b98(tr7 tr7Var, vc9 vc9Var) {
        this.a = tr7Var;
        this.b = vc9Var;
    }

    public final void a(aj3 aj3Var) {
        vc9 vc9Var;
        vc9 vc9Var2;
        vc9 vc9Var3 = this.b;
        lu2 lu2Var = d;
        if (vc9Var3 != lu2Var) {
            aj3Var.g(vc9Var3);
            return;
        }
        synchronized (this) {
            vc9Var = this.b;
            if (vc9Var != lu2Var) {
                vc9Var2 = vc9Var;
            } else {
                this.a = new mt6(this.a, aj3Var, (byte) 14);
                vc9Var2 = null;
            }
        }
        if (vc9Var2 != null) {
            aj3Var.g(vc9Var);
        }
    }

    @Override // vc9
    public final Object get() {
        return this.b.get();
    }
}
