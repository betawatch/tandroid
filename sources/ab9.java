// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb9 b;

    public /* synthetic */ ab9(kb9 kb9Var, byte b) {
        this.a = b;
        this.b = kb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kb9 kb9Var = this.b;
        switch (b) {
            case 0:
                kb9Var.c();
                break;
            case 1:
                kb9Var.d();
                break;
            case 2:
                kb9Var.g(false);
                break;
            default:
                kb9Var.e();
                break;
        }
    }
}
