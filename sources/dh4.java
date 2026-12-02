// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
