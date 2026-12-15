// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j28 implements x59 {
    public static final ms7 c = new ms7(9);
    public static final gt2 d = new gt2(6);
    public mg3 a;
    public volatile x59 b;

    public j28(ms7 ms7Var, x59 x59Var) {
        this.a = ms7Var;
        this.b = x59Var;
    }

    public final void a(mg3 mg3Var) {
        x59 x59Var;
        x59 x59Var2;
        x59 x59Var3 = this.b;
        gt2 gt2Var = d;
        if (x59Var3 != gt2Var) {
            mg3Var.d(x59Var3);
            return;
        }
        synchronized (this) {
            x59Var = this.b;
            if (x59Var != gt2Var) {
                x59Var2 = x59Var;
            } else {
                this.a = new et6(this.a, mg3Var, (byte) 13);
                x59Var2 = null;
            }
        }
        if (x59Var2 != null) {
            mg3Var.d(x59Var);
        }
    }

    @Override // x59
    public final Object get() {
        return this.b.get();
    }
}
