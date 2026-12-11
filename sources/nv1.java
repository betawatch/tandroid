// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nv1 extends u11 {
    public final /* synthetic */ td2 d;
    public final /* synthetic */ rv1 e;

    public nv1(rv1 rv1Var, td2 td2Var) {
        this.e = rv1Var;
        this.d = td2Var;
    }

    @Override // u11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        am.g3(new jq1(this.e.a, (byte) 8), 250L);
    }

    @Override // u11
    public final void d() {
        hw1 hw1Var = this.e.a;
        td2 td2Var = this.d;
        hw1Var.yc = td2Var.getMessageObject().f1();
        hw1Var.zc = 2;
        hw1Var.Ac = null;
        td2Var.invalidate();
    }
}
