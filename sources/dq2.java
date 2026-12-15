// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                uv7 notificationCenter = iq2Var.getNotificationCenter();
                int i = oj7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
