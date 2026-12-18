// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr2 b;

    public /* synthetic */ ir2(nr2 nr2Var, byte b) {
        this.a = b;
        this.b = nr2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr2 nr2Var = this.b;
        switch (b) {
            case 0:
                nr2Var.i0();
                break;
            default:
                v18 notificationCenter = nr2Var.getNotificationCenter();
                int i = ep7.z5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
