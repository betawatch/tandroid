// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e38 b;

    public /* synthetic */ v28(e38 e38Var, byte b) {
        this.a = b;
        this.b = e38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e38 e38Var = this.b;
        switch (b) {
            case 0:
            case 2:
                e38Var.c();
                break;
            case 1:
                e38Var.getClass();
                e38Var.i = new v28(e38Var, (byte) 2);
                break;
            default:
                e38Var.o();
                break;
        }
    }
}
