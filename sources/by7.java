// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class by7 implements tb1 {
    public final dt4 a;
    public final /* synthetic */ cy7 b;

    public by7(cy7 cy7Var, dt4 dt4Var) {
        this.b = cy7Var;
        this.a = dt4Var;
    }

    @Override // tb1
    public final void cancel() {
        cy7 cy7Var = this.b;
        xs xsVar = cy7Var.b;
        dt4 dt4Var = this.a;
        xsVar.remove(dt4Var);
        if (yv5.a(cy7Var.c, dt4Var)) {
            dt4Var.a();
            cy7Var.c = null;
        }
        dt4Var.b.remove(this);
        tu4 tu4Var = dt4Var.c;
        if (tu4Var != null) {
            tu4Var.invoke();
        }
        dt4Var.c = null;
    }
}
