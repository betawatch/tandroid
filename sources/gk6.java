// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk6 implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn6 b;

    public /* synthetic */ gk6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.b[nn6Var.a].d();
                nn6Var.z1(true, true);
                break;
            default:
                nn6Var.o0 = true;
                if (nn6Var.a != 0) {
                    nn6Var.L1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
