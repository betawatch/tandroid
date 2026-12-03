// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class uaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cda b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ uaa(cda cdaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.getMessagesController().X3(updates, false);
                break;
            default:
                cdaVar.getMessagesController().X3(updates, false);
                break;
        }
    }
}
