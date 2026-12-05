// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ay7 implements m76, tb1 {
    public final h76 a;
    public final dt4 b;
    public by7 c;
    public final /* synthetic */ cy7 d;

    public ay7(cy7 cy7Var, h76 h76Var, dt4 dt4Var) {
        dt4Var.getClass();
        this.d = cy7Var;
        this.a = h76Var;
        this.b = dt4Var;
        h76Var.a(this);
    }

    @Override // m76
    public final void b(p76 p76Var, f76 f76Var) {
        if (f76Var == f76.ON_START) {
            cy7 cy7Var = this.d;
            xs xsVar = cy7Var.b;
            dt4 dt4Var = this.b;
            xsVar.addLast(dt4Var);
            by7 by7Var = new by7(cy7Var, dt4Var);
            dt4Var.b.add(by7Var);
            cy7Var.c();
            dt4Var.c = new f23(0, cy7Var, cy7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = by7Var;
            return;
        }
        if (f76Var != f76.ON_STOP) {
            if (f76Var == f76.ON_DESTROY) {
                cancel();
            }
        } else {
            by7 by7Var2 = this.c;
            if (by7Var2 != null) {
                by7Var2.cancel();
            }
        }
    }

    @Override // tb1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        by7 by7Var = this.c;
        if (by7Var != null) {
            by7Var.cancel();
        }
        this.c = null;
    }
}
