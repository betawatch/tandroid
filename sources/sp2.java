// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp2 b;

    public /* synthetic */ sp2(xp2 xp2Var, byte b) {
        this.a = b;
        this.b = xp2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xp2 xp2Var = this.b;
        switch (b) {
            case 0:
                xp2Var.b0();
                break;
            default:
                dv7 notificationCenter = xp2Var.getNotificationCenter();
                int i = xi7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
