// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class do6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c56 b;
    public final /* synthetic */ mo6 c;

    public /* synthetic */ do6(c56 c56Var, mo6 mo6Var, byte b) {
        this.a = b;
        this.b = c56Var;
        this.c = mo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo6 mo6Var = this.c;
        c56 c56Var = this.b;
        switch (b) {
            case 0:
                c56Var.run();
                mo6Var.a();
                break;
            default:
                c56Var.run();
                mo6Var.a();
                break;
        }
    }
}
