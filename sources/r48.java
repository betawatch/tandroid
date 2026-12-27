// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class r48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c58 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ r48(c58 c58Var, long j, long j2, byte b) {
        this.a = b;
        this.b = c58Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        c58 c58Var = this.b;
        switch (b) {
            case 0:
                c58Var.J = j2;
                c58Var.K = j;
                break;
            default:
                c58Var.i(j2, j);
                break;
        }
    }
}
