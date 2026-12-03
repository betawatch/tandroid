// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qw7 implements b76, sb1 {
    public final w66 a;
    public final ts4 b;
    public rw7 c;
    public final /* synthetic */ sw7 d;

    public qw7(sw7 sw7Var, w66 w66Var, ts4 ts4Var) {
        ts4Var.getClass();
        this.d = sw7Var;
        this.a = w66Var;
        this.b = ts4Var;
        w66Var.a(this);
    }

    @Override // b76
    public final void b(e76 e76Var, u66 u66Var) {
        if (u66Var == u66.ON_START) {
            sw7 sw7Var = this.d;
            ws wsVar = sw7Var.b;
            ts4 ts4Var = this.b;
            wsVar.addLast(ts4Var);
            rw7 rw7Var = new rw7(sw7Var, ts4Var);
            ts4Var.b.add(rw7Var);
            sw7Var.c();
            ts4Var.c = new f23(0, sw7Var, sw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = rw7Var;
            return;
        }
        if (u66Var != u66.ON_STOP) {
            if (u66Var == u66.ON_DESTROY) {
                cancel();
            }
        } else {
            rw7 rw7Var2 = this.c;
            if (rw7Var2 != null) {
                rw7Var2.cancel();
            }
        }
    }

    @Override // sb1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        rw7 rw7Var = this.c;
        if (rw7Var != null) {
            rw7Var.cancel();
        }
        this.c = null;
    }
}
