// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qr3 b;

    public /* synthetic */ hr3(qr3 qr3Var, byte b) {
        this.a = b;
        this.b = qr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qr3 qr3Var = this.b;
        switch (b) {
            case 0:
                qr3Var.h = true;
                qr3Var.d(null);
                break;
            case 1:
                qr3Var.d(null);
                break;
            case 2:
                qr3Var.d(null);
                break;
            default:
                qr3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
