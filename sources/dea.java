// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ dea(rga rgaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new rea(rgaVar, message, z, (byte) 1));
                break;
            default:
                rgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new rea(rgaVar, message, z, (byte) 0));
                break;
        }
    }
}
