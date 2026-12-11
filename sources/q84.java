// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class q84 implements td6, sv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ q84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // sv2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        fo8 fo8Var = (fo8) obj;
        switch (b) {
            case 1:
                fo8Var.d(f);
                break;
            default:
                fo8Var.R(f);
                break;
        }
    }

    @Override // td6
    public final void invoke(Object obj) {
        ((sn8) obj).q(this.b);
    }
}
