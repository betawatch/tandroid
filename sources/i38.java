// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t38 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ i38(t38 t38Var, long j, long j2, byte b) {
        this.a = b;
        this.b = t38Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        t38 t38Var = this.b;
        switch (b) {
            case 0:
                t38Var.J = j2;
                t38Var.K = j;
                break;
            default:
                t38Var.i(j2, j);
                break;
        }
    }
}
