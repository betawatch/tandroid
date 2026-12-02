// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi7 b;

    public /* synthetic */ te(mi7 mi7Var, byte b) {
        this.a = b;
        this.b = mi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi7 mi7Var = this.b;
        switch (b) {
            case 0:
                mi7Var.i(false);
                break;
            case 1:
                mi7Var.i(false);
                break;
            default:
                mi7Var.i(true);
                break;
        }
    }
}
