// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class oj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ oj7(ml7 ml7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = ml7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        ml7 ml7Var = this.b;
        switch (b) {
            case 0:
                dv7 notificationCenter = ml7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                break;
            default:
                dv7 notificationCenter2 = ml7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
