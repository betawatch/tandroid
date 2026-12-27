// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fh1 implements eke {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n95 b;

    public /* synthetic */ fh1(n95 n95Var, byte b) {
        this.a = b;
        this.b = n95Var;
    }

    @Override // eke
    public final void run() {
        byte b = this.a;
        n95 n95Var = this.b;
        switch (b) {
            case 0:
                n95Var.flush();
                break;
            default:
                n95Var.b();
                break;
        }
    }
}
