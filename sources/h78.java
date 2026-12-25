// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h78 implements ud1 {
    public final xy4 a;
    public final /* synthetic */ i78 b;

    public h78(i78 i78Var, xy4 xy4Var) {
        this.b = i78Var;
        this.a = xy4Var;
    }

    @Override // ud1
    public final void cancel() {
        i78 i78Var = this.b;
        lu luVar = i78Var.b;
        xy4 xy4Var = this.a;
        luVar.remove(xy4Var);
        if (n46.a(i78Var.c, xy4Var)) {
            xy4Var.a();
            i78Var.c = null;
        }
        xy4Var.b.remove(this);
        y05 y05Var = xy4Var.c;
        if (y05Var != null) {
            y05Var.invoke();
        }
        xy4Var.c = null;
    }
}
