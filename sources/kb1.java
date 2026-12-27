// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc1 b;

    public /* synthetic */ kb1(gc1 gc1Var, byte b) {
        this.a = b;
        this.b = gc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gc1 gc1Var = this.b;
        switch (b) {
            case 0:
                gc1Var.t0(false);
                break;
            default:
                gc1Var.k0();
                break;
        }
    }
}
