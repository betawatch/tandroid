// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class s27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ s27(q57 q57Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                try {
                    q57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            default:
                try {
                    q57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
