// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i68 b;

    public /* synthetic */ f68(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.c = null;
                p77 p77Var = i68Var.a;
                if (p77Var != null) {
                    p77Var.e0();
                    break;
                }
                break;
            default:
                i68Var.b();
                break;
        }
    }
}
