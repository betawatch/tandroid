// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ dt7(pt7 pt7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.G = j2;
                pt7Var.H = j;
                break;
            default:
                pt7Var.i(j2, j);
                break;
        }
    }
}
