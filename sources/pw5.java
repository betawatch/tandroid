// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw5 b;
    public final /* synthetic */ ca8 c;

    public /* synthetic */ pw5(rw5 rw5Var, ca8 ca8Var, byte b) {
        this.a = b;
        this.b = rw5Var;
        this.c = ca8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca8 ca8Var = this.c;
        rw5 rw5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new pw5(rw5Var, ca8Var, (byte) 1));
                break;
            default:
                rw5Var.i = ca8Var.a;
                break;
        }
    }
}
