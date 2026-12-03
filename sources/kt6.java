// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ kt6(iw6 iw6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = iw6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                try {
                    iw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            default:
                try {
                    iw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
