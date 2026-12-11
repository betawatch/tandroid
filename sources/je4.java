// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class je4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ pe4 c;

    public /* synthetic */ je4(qe4 qe4Var, pe4 pe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = pe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pe4 pe4Var = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.k(pe4Var, null);
                pe4Var.f.freeResources();
                break;
            default:
                pe4Var.l = null;
                qe4Var.H0.remove(pe4Var);
                pe4Var.k = true;
                break;
        }
    }
}
