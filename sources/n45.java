// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p45 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ n45(p45 p45Var, boolean z, byte b) {
        this.a = b;
        this.b = p45Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        p45 p45Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    p45Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    p45Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
