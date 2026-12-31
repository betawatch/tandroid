// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ku7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ku7(vu7 vu7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = vu7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        vu7 vu7Var = this.b;
        switch (b) {
            case 0:
                vu7Var.J = j2;
                vu7Var.K = j;
                break;
            default:
                vu7Var.i(j2, j);
                break;
        }
    }
}
