// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                rt7 notificationCenter = op2Var.getNotificationCenter();
                int i = kh7.u5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
