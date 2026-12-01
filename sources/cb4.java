// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb4 b;

    public /* synthetic */ cb4(mb4 mb4Var, byte b) {
        this.a = b;
        this.b = mb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mb4 mb4Var = this.b;
        switch (b) {
            case 0:
                mb4Var.s();
                break;
            default:
                mb4Var.requestLayout();
                break;
        }
    }
}
