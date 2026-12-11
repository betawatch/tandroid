// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ tu6(rx6 rx6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = rx6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                try {
                    rx6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            default:
                try {
                    rx6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}
