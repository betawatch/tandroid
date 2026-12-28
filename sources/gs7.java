// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;

    public /* synthetic */ gs7(ls7 ls7Var, byte b) {
        this.a = b;
        this.b = ls7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                nm.x1(ls7Var.k1);
                break;
            default:
                nm.J3(ls7Var.l1.getEditText());
                break;
        }
    }
}
