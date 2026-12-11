// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ew7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ew7(pw7 pw7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = pw7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        pw7 pw7Var = this.b;
        switch (b) {
            case 0:
                pw7Var.G = j2;
                pw7Var.H = j;
                break;
            default:
                pw7Var.i(j2, j);
                break;
        }
    }
}
