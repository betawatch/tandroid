// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ qs6(ov6 ov6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = ov6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ov6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            default:
                try {
                    ov6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
        }
    }
}
