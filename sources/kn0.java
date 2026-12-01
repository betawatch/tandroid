// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
