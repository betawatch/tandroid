// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f78 b;

    public /* synthetic */ d78(f78 f78Var, byte b) {
        this.a = b;
        this.b = f78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f78 f78Var = this.b;
        switch (b) {
            case 0:
                f78Var.k0();
                break;
            default:
                f78Var.j0();
                break;
        }
    }
}
