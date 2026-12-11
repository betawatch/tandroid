// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class r84 implements td6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a94 b;

    public /* synthetic */ r84(a94 a94Var, byte b) {
        this.a = b;
        this.b = a94Var;
    }

    @Override // td6
    public final void invoke(Object obj) {
        byte b = this.a;
        a94 a94Var = this.b;
        sn8 sn8Var = (sn8) obj;
        switch (b) {
            case 2:
                sn8Var.K(a94Var.P);
                break;
            default:
                sn8Var.C(a94Var.R);
                break;
        }
    }
}
