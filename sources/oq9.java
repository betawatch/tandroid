// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq9 b;

    public /* synthetic */ oq9(rq9 rq9Var, byte b) {
        this.a = b;
        this.b = rq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rq9 rq9Var = this.b;
        switch (b) {
            case 0:
                if (rq9Var.W != 0) {
                    rq9Var.V = true;
                    break;
                }
                break;
            default:
                rq9Var.c();
                break;
        }
    }
}
