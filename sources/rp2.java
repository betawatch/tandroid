// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp2 b;

    public /* synthetic */ rp2(wp2 wp2Var, byte b) {
        this.a = b;
        this.b = wp2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wp2 wp2Var = this.b;
        switch (b) {
            case 0:
                wp2Var.c0();
                break;
            default:
                ru7 notificationCenter = wp2Var.getNotificationCenter();
                int i = li7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
