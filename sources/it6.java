// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class it6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ it6(gw6 gw6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = gw6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        gw6 gw6Var = this.b;
        switch (b) {
            case 0:
                try {
                    gw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            default:
                try {
                    gw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
