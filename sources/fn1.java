// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ fn1(gw1 gw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.R9(j2, j);
                break;
            default:
                gw1Var.p9(j2, j);
                break;
        }
    }
}
