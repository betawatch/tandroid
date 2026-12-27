// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class e27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ e27(c57 c57Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                try {
                    c57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            default:
                try {
                    c57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
        }
    }
}
