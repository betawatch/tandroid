// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw5 b;
    public final /* synthetic */ lf6 c;

    public /* synthetic */ cf6(pw5 pw5Var, lf6 lf6Var, byte b) {
        this.a = b;
        this.b = pw5Var;
        this.c = lf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lf6 lf6Var = this.c;
        pw5 pw5Var = this.b;
        switch (b) {
            case 0:
                pw5Var.run();
                lf6Var.a();
                break;
            default:
                pw5Var.run();
                lf6Var.a();
                break;
        }
    }
}
