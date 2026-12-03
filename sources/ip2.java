// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np2 b;

    public /* synthetic */ ip2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                np2Var.b0();
                break;
            default:
                ds7 notificationCenter = np2Var.getNotificationCenter();
                int i = yg7.s5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
