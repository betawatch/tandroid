// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a35 b;
    public final /* synthetic */ xkc c;

    public /* synthetic */ g25(a35 a35Var, xkc xkcVar, byte b) {
        this.a = b;
        this.b = a35Var;
        this.c = xkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.c;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                break;
            case 1:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                break;
            default:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                break;
        }
    }
}
