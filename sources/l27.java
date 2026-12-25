// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class l27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ l27(i57 i57Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                try {
                    i57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            default:
                try {
                    i57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
