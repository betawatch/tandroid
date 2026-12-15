// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ fx7(qx7 qx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        qx7 qx7Var = this.b;
        switch (b) {
            case 0:
                qx7Var.G = j2;
                qx7Var.H = j;
                break;
            default:
                qx7Var.i(j2, j);
                break;
        }
    }
}
