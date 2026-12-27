// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ds2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is2 b;

    public /* synthetic */ ds2(is2 is2Var, byte b) {
        this.a = b;
        this.b = is2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        is2 is2Var = this.b;
        switch (b) {
            case 0:
                is2Var.j0();
                break;
            default:
                e38 notificationCenter = is2Var.getNotificationCenter();
                int i = kq7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
