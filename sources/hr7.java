// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class hr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ hr7(ms7 ms7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                q28 notificationCenter = ms7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                break;
            default:
                q28 notificationCenter2 = ms7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
