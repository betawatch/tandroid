// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ qp2(wp2 wp2Var, long j, byte b) {
        this.a = b;
        this.b = wp2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        wp2 wp2Var = this.b;
        switch (b) {
            case 0:
                wp2Var.b0(j);
                break;
            default:
                wp2Var.presentFragment(hw1.ha(j));
                break;
        }
    }
}
