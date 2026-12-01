// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on0 b;

    public /* synthetic */ kn0(on0 on0Var, byte b) {
        this.a = b;
        this.b = on0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        on0 on0Var = this.b;
        switch (b) {
            case 0:
                on0Var.dismiss();
                break;
            default:
                on0Var.onBackPressed();
                break;
        }
    }
}
