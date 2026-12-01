// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
