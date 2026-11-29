// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class c8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ c8a(jaa jaaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                jaaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
