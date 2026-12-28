// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ hd1(id1 id1Var, boolean z, byte b) {
        this.a = b;
        this.b = id1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    id1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    id1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
