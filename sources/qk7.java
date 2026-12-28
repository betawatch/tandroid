// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl7 b;
    public final /* synthetic */ qvb c;

    public /* synthetic */ qk7(xl7 xl7Var, qvb qvbVar, byte b) {
        this.a = b;
        this.b = xl7Var;
        this.c = qvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qvb qvbVar = this.c;
        xl7 xl7Var = this.b;
        switch (b) {
            case 0:
                yv7 notificationCenter = xl7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, qvbVar, 0, bool, bool);
                break;
            default:
                yv7 notificationCenter2 = xl7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, qvbVar, 0, bool2, bool2);
                break;
        }
    }
}
