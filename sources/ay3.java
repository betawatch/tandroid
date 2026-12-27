// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ay3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy3 b;
    public final /* synthetic */ dy3 c;

    public /* synthetic */ ay3(cy3 cy3Var, dy3 dy3Var, byte b) {
        this.a = b;
        this.b = cy3Var;
        this.c = dy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dy3 dy3Var = this.c;
        cy3 cy3Var = this.b;
        switch (b) {
            case 0:
                dy3Var.J(cy3Var.a, cy3Var.b);
                break;
            default:
                dy3Var.z(cy3Var.a, cy3Var.b);
                break;
        }
    }
}
