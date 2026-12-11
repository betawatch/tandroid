// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ie4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ie4(qe4 qe4Var, int i, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                ef4 ef4Var = qe4Var.g0;
                if (ef4Var != null) {
                    ef4Var.b(qe4Var, i);
                }
                qe4Var.g();
                break;
            case 1:
                qe4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                qe4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                qe4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
