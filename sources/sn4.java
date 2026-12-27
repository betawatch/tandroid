// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn4 b;

    public /* synthetic */ sn4(tn4 tn4Var, byte b) {
        this.a = b;
        this.b = tn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tn4 tn4Var = this.b;
        switch (b) {
            case 0:
                tn4Var.d();
                break;
            case 1:
                tn4Var.a();
                break;
            default:
                tn4Var.b(tn4Var.H);
                break;
        }
    }
}
