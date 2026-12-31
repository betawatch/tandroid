// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ct6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw6 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ ct6(cw6 cw6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = document;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                try {
                    cw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            default:
                try {
                    cw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
