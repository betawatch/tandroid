// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op2 b;

    public /* synthetic */ jp2(op2 op2Var, byte b) {
        this.a = b;
        this.b = op2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                op2Var.b0();
                break;
            default:
                es7 notificationCenter = op2Var.getNotificationCenter();
                int i = ah7.u5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
