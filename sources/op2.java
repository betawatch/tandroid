// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp2 b;

    public /* synthetic */ op2(tp2 tp2Var, byte b) {
        this.a = b;
        this.b = tp2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tp2 tp2Var = this.b;
        switch (b) {
            case 0:
                tp2Var.j0();
                break;
            default:
                yv7 notificationCenter = tp2Var.getNotificationCenter();
                int i = gj7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
