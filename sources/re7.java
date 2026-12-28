// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class re7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ v4d c;

    public /* synthetic */ re7(gj7 gj7Var, v4d v4dVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = v4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v4d v4dVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                if (v4dVar != null) {
                    gj7Var.w5 = v4dVar;
                    gj7Var.getNotificationCenter().k(yv7.a6, new Object[0]);
                    break;
                }
                break;
            default:
                yg7 yg7Var = gj7Var.v5;
                if (v4dVar != null) {
                    gj7Var.w5 = v4dVar;
                    gj7Var.getNotificationCenter().k(yv7.a6, new Object[0]);
                }
                nm.r(yg7Var);
                nm.i3(yg7Var, 3600010L);
                break;
        }
    }
}
