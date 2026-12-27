// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t10 b;

    public /* synthetic */ j10(t10 t10Var, byte b) {
        this.a = b;
        this.b = t10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t10 t10Var = this.b;
        switch (b) {
            case 0:
                t10Var.onBackPressed();
                break;
            default:
                t10Var.W0();
                break;
        }
    }
}
