// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs2 b;

    public /* synthetic */ cs2(hs2 hs2Var, byte b) {
        this.a = b;
        this.b = hs2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs2 hs2Var = this.b;
        switch (b) {
            case 0:
                hs2Var.j0();
                break;
            default:
                q28 notificationCenter = hs2Var.getNotificationCenter();
                int i = wp7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
