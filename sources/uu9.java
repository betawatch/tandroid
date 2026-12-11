// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class uu9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj9 b;

    public /* synthetic */ uu9(uj9 uj9Var, byte b) {
        this.a = b;
        this.b = uj9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        uj9 uj9Var = this.b;
        switch (b) {
            case 0:
                ((ww9) uj9Var.b).i.post(new lw9(uj9Var, exc, (byte) 0));
                break;
            default:
                ((ww9) uj9Var.b).i.post(new lw9(uj9Var, exc, (byte) 1));
                break;
        }
    }
}
