// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class jr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ jr6(iu6 iu6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                try {
                    iu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            default:
                try {
                    iu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
