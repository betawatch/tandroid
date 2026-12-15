// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                rv7 notificationCenter = iq2Var.getNotificationCenter();
                int i = lj7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
