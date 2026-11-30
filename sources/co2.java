// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho2 b;

    public /* synthetic */ co2(ho2 ho2Var, byte b) {
        this.a = b;
        this.b = ho2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ho2 ho2Var = this.b;
        switch (b) {
            case 0:
                ho2Var.a0();
                break;
            default:
                lq7 notificationCenter = ho2Var.getNotificationCenter();
                int i = ef7.s5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
