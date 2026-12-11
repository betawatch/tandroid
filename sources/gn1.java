// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ gn1(hw1 hw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.V9(j2, j);
                break;
            default:
                hw1Var.t9(j2, j);
                break;
        }
    }
}
