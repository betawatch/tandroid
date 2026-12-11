// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;
    public final /* synthetic */ j15 c;

    public /* synthetic */ a0b(d3b d3bVar, j15 j15Var, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = j15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j15 j15Var = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                if (j15Var != null) {
                    j15Var.dismiss();
                    d3bVar.M0 = true;
                }
                d3bVar.dismiss();
                break;
            default:
                if (j15Var != null) {
                    j15Var.dismiss();
                    d3bVar.M0 = true;
                }
                d3bVar.dismiss();
                break;
        }
    }
}
