// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class he7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ tub c;

    public /* synthetic */ he7(gj7 gj7Var, tub tubVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = tubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tub tubVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.g(tubVar);
                break;
            case 1:
                gj7Var.getNotificationCenter().k(93, tubVar);
                break;
            case 2:
                gj7Var.E(tubVar.id, true);
                break;
            case 3:
                gj7Var.getNotificationCenter().k(93, tubVar);
                break;
            case 4:
                gj7Var.getNotificationCenter().k(yv7.A5, Long.valueOf(tubVar.id), Boolean.valueOf(tubVar.forum), Boolean.valueOf(tubVar.forum_tabs), Boolean.valueOf(tubVar.forum_sidebar));
                break;
            default:
                gj7Var.o5(null);
                gj7Var.getNotificationCenter().k(yv7.c6, Long.valueOf(tubVar.id), Boolean.valueOf(tubVar.collapsed_in_dialogs));
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}
