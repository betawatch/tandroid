// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq0 b;

    public /* synthetic */ cq0(rq0 rq0Var, byte b) {
        this.a = b;
        this.b = rq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rq0 rq0Var = this.b;
        switch (b) {
            case 0:
                rq0Var.a(null);
                break;
            default:
                cn.g3(new cq0(rq0Var, (byte) 0));
                break;
        }
    }
}
