// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ sma(xoa xoaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.getMessagesController().f4(updates, false);
                break;
            default:
                xoaVar.getMessagesController().f4(updates, false);
                break;
        }
    }
}
