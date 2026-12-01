// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh4 b;

    public /* synthetic */ dh4(fh4 fh4Var, byte b) {
        this.a = b;
        this.b = fh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh4 fh4Var = this.b;
        switch (b) {
            case 0:
                fh4Var.d();
                break;
            case 1:
                fh4Var.a();
                break;
            default:
                fh4Var.b(fh4Var.E);
                break;
        }
    }
}
