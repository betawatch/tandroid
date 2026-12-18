// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ qq7(sr7 sr7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = sr7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        sr7 sr7Var = this.b;
        switch (b) {
            case 0:
                v18 notificationCenter = sr7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                break;
            default:
                v18 notificationCenter2 = sr7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
