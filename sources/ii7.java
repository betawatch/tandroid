// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ii7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ ii7(gk7 gk7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = gk7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        gk7 gk7Var = this.b;
        switch (b) {
            case 0:
                yt7 notificationCenter = gk7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                break;
            default:
                yt7 notificationCenter2 = gk7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
