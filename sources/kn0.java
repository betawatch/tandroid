// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
