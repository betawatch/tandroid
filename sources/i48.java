// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class i48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t48 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ i48(t48 t48Var, long j, long j2, byte b) {
        this.a = b;
        this.b = t48Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        t48 t48Var = this.b;
        switch (b) {
            case 0:
                t48Var.J = j2;
                t48Var.K = j;
                break;
            default:
                t48Var.i(j2, j);
                break;
        }
    }
}
