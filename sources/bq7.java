// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;
    public final /* synthetic */ nq7 c;

    public /* synthetic */ bq7(rq7 rq7Var, nq7 nq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
        this.c = nq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nq7 nq7Var = this.c;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.z1(nq7Var);
                break;
            default:
                rq7Var.getClass();
                nq7Var.K = null;
                g6e g6eVar = new g6e();
                g6eVar.max_position = nq7Var.J;
                rq7Var.getConnectionsManager().sendRequest(g6eVar, new up7(rq7Var, (byte) 1));
                break;
        }
    }
}
