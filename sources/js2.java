// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class js2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os2 b;

    public /* synthetic */ js2(os2 os2Var, byte b) {
        this.a = b;
        this.b = os2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        os2 os2Var = this.b;
        switch (b) {
            case 0:
                os2Var.i0();
                break;
            default:
                v28 notificationCenter = os2Var.getNotificationCenter();
                int i = cq7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
