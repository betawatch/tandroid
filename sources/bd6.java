// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu5 b;
    public final /* synthetic */ kd6 c;

    public /* synthetic */ bd6(gu5 gu5Var, kd6 kd6Var, byte b) {
        this.a = b;
        this.b = gu5Var;
        this.c = kd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kd6 kd6Var = this.c;
        gu5 gu5Var = this.b;
        switch (b) {
            case 0:
                gu5Var.run();
                kd6Var.a();
                break;
            default:
                gu5Var.run();
                kd6Var.a();
                break;
        }
    }
}
