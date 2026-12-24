// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq2 b;

    public /* synthetic */ bq2(gq2 gq2Var, byte b) {
        this.a = b;
        this.b = gq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gq2 gq2Var = this.b;
        switch (b) {
            case 0:
                gq2Var.b0();
                break;
            default:
                xw7 notificationCenter = gq2Var.getNotificationCenter();
                int i = pk7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
