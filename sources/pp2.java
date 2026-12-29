// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up2 b;

    public /* synthetic */ pp2(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.j0();
                break;
            default:
                ex7 notificationCenter = up2Var.getNotificationCenter();
                int i = mk7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
