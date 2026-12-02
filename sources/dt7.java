// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
