// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class e47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;

    public /* synthetic */ e47(v47 v47Var, byte b) {
        this.a = b;
        this.b = v47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.m0(new e47(v47Var, (byte) 1));
                break;
            default:
                v47Var.p0();
                break;
        }
    }
}
