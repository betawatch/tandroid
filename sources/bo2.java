// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go2 b;

    public /* synthetic */ bo2(go2 go2Var, byte b) {
        this.a = b;
        this.b = go2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                go2Var.Z();
                break;
            default:
                ep7 notificationCenter = go2Var.getNotificationCenter();
                int i = ce7.s5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
