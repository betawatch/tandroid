// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o98 implements kd9 {
    public static final ns7 c = new ns7(14);
    public static final fv2 d = new fv2(6);
    public vj3 a;
    public volatile kd9 b;

    public o98(ns7 ns7Var, kd9 kd9Var) {
        this.a = ns7Var;
        this.b = kd9Var;
    }

    public final void a(vj3 vj3Var) {
        kd9 kd9Var;
        kd9 kd9Var2;
        kd9 kd9Var3 = this.b;
        fv2 fv2Var = d;
        if (kd9Var3 != fv2Var) {
            vj3Var.g(kd9Var3);
            return;
        }
        synchronized (this) {
            kd9Var = this.b;
            if (kd9Var != fv2Var) {
                kd9Var2 = kd9Var;
            } else {
                this.a = new rt6(this.a, vj3Var, (byte) 16);
                kd9Var2 = null;
            }
        }
        if (kd9Var2 != null) {
            vj3Var.g(kd9Var);
        }
    }

    @Override // kd9
    public final Object get() {
        return this.b.get();
    }
}
