// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq3 b;

    public /* synthetic */ nq3(rq3 rq3Var, byte b) {
        this.a = b;
        this.b = rq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rq3 rq3Var = this.b;
        switch (b) {
            case 0:
                rq3Var.X(false);
                break;
            default:
                rq3Var.O(true);
                break;
        }
    }
}
