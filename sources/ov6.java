// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ov6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ ov6(my6 my6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                try {
                    my6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            default:
                try {
                    my6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
