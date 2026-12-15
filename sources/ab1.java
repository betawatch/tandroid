// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb1 b;

    public /* synthetic */ ab1(cb1 cb1Var, byte b) {
        this.a = b;
        this.b = cb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cb1 cb1Var = this.b;
        switch (b) {
            case 0:
                cb1Var.x = false;
                cb1Var.c();
                break;
            default:
                cb1Var.a.setVisibility(4);
                break;
        }
    }
}
