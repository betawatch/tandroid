// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt4 b;
    public final /* synthetic */ rx9 c;

    public /* synthetic */ bt4(gt4 gt4Var, rx9 rx9Var, byte b) {
        this.a = b;
        this.b = gt4Var;
        this.c = rx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rx9 rx9Var = this.c;
        gt4 gt4Var = this.b;
        gt4Var.getClass();
        switch (b) {
            case 0:
                an.i3(new bt4(gt4Var, rx9Var, (byte) 1), 320L);
                break;
            default:
                rx9Var.a(new eq3(gt4Var, (byte) 9));
                break;
        }
    }
}
