// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class np2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp2 b;

    public /* synthetic */ np2(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                sp2Var.b0();
                break;
            default:
                yt7 notificationCenter = sp2Var.getNotificationCenter();
                int i = qh7.w5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
