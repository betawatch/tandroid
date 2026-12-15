// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ jea(rga rgaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                rgaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
