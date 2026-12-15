// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class iea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ iea(qga qgaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                qgaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
