// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rw7 implements sb1 {
    public final ts4 a;
    public final /* synthetic */ sw7 b;

    public rw7(sw7 sw7Var, ts4 ts4Var) {
        this.b = sw7Var;
        this.a = ts4Var;
    }

    @Override // sb1
    public final void cancel() {
        sw7 sw7Var = this.b;
        ws wsVar = sw7Var.b;
        ts4 ts4Var = this.a;
        wsVar.remove(ts4Var);
        if (ov5.a(sw7Var.c, ts4Var)) {
            ts4Var.a();
            sw7Var.c = null;
        }
        ts4Var.b.remove(this);
        ju4 ju4Var = ts4Var.c;
        if (ju4Var != null) {
            ju4Var.invoke();
        }
        ts4Var.c = null;
    }
}
