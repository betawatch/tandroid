// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ gma(noa noaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                noaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
