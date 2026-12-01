// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;
    public final /* synthetic */ hc9 c;

    public /* synthetic */ dm9(in9 in9Var, hc9 hc9Var, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = hc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc9 hc9Var = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                in9Var.setItemAnimator(hc9Var);
                break;
            case 1:
                in9Var.setItemAnimator(hc9Var);
                break;
            default:
                in9Var.setItemAnimator(hc9Var);
                break;
        }
    }
}
