// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk0 b;

    public /* synthetic */ fk0(hk0 hk0Var, byte b) {
        this.a = b;
        this.b = hk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                hk0Var.a(null, false);
                break;
            default:
                hk0Var.b(true);
                break;
        }
    }
}
