// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class rv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ rv6(py6 py6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                try {
                    py6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            default:
                try {
                    py6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
