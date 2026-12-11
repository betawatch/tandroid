// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ gf2(of2 of2Var, long j, byte b) {
        this.a = b;
        this.b = of2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        of2 of2Var = this.b;
        switch (b) {
            case 0:
                of2Var.n = j;
                of2Var.r = true;
                of2Var.e0();
                break;
            default:
                of2Var.j0(j);
                break;
        }
    }
}
