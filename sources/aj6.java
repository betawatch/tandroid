// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;

    public /* synthetic */ aj6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ej6Var.b();
                break;
            case 1:
                ej6Var.v(new pxe(), false);
                break;
            default:
                ej6Var.c();
                break;
        }
    }
}
