// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ sr6(qu6 qu6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = qu6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                try {
                    qu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            default:
                try {
                    qu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }
}
