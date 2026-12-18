// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l47 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ n17(l47 l47Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = l47Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        l47 l47Var = this.b;
        switch (b) {
            case 0:
                try {
                    l47Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            default:
                try {
                    l47Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
