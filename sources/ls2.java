// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs2 b;

    public /* synthetic */ ls2(qs2 qs2Var, byte b) {
        this.a = b;
        this.b = qs2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qs2 qs2Var = this.b;
        switch (b) {
            case 0:
                qs2Var.i0();
                break;
            default:
                j38 notificationCenter = qs2Var.getNotificationCenter();
                int i = pq7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
