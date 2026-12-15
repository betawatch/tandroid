// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ pf2(xf2 xf2Var, long j, byte b) {
        this.a = b;
        this.b = xf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xf2 xf2Var = this.b;
        switch (b) {
            case 0:
                xf2Var.n = j;
                xf2Var.r = true;
                xf2Var.e0();
                break;
            default:
                xf2Var.j0(j);
                break;
        }
    }
}
