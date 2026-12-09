// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ fv6(dy6 dy6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = dy6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                try {
                    dy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            default:
                try {
                    dy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
