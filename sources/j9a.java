// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p00 b;

    public /* synthetic */ j9a(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                nm.J3(((n8a) p00Var.j2).h);
                break;
            default:
                p00Var.requestFocus();
                break;
        }
    }
}
