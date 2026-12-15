// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq2 b;

    public /* synthetic */ dq2(iq2 iq2Var, byte b) {
        this.a = b;
        this.b = iq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                iq2Var.c0();
                break;
            default:
                sv7 notificationCenter = iq2Var.getNotificationCenter();
                int i = mj7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
