// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ut6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ ut6(sw6 sw6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                try {
                    sw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            default:
                try {
                    sw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}
