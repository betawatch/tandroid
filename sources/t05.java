// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t05 implements av3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w05 b;

    public /* synthetic */ t05(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.b(f / 1000.0f);
                break;
            default:
                w05Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
