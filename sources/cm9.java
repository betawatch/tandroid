// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn9 b;
    public final /* synthetic */ gc9 c;

    public /* synthetic */ cm9(hn9 hn9Var, gc9 gc9Var, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = gc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gc9 gc9Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.setItemAnimator(gc9Var);
                break;
            case 1:
                hn9Var.setItemAnimator(gc9Var);
                break;
            default:
                hn9Var.setItemAnimator(gc9Var);
                break;
        }
    }
}
