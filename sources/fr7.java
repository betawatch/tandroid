// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class fr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or7 b;

    public /* synthetic */ fr7(or7 or7Var, byte b) {
        this.a = b;
        this.b = or7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        or7 or7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                or7Var.c();
                break;
            case 1:
                or7Var.getClass();
                or7Var.i = new fr7(or7Var, (byte) 2);
                break;
            default:
                or7Var.o();
                break;
        }
    }
}
