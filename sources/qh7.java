// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ qh7(pj7 pj7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = pj7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        pj7 pj7Var = this.b;
        switch (b) {
            case 0:
                es7 notificationCenter = pj7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(31, tL_chatFull, 0, bool, bool);
                break;
            default:
                es7 notificationCenter2 = pj7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(31, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
