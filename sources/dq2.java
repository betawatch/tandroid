// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ov7 notificationCenter = iq2Var.getNotificationCenter();
                int i = ij7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
