// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rea(rga rgaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.c0(message.id);
                rgaVar.h0(message.id, z);
                break;
            case 1:
                rgaVar.c0(message.id);
                rgaVar.h0(message.id, z);
                break;
            default:
                rgaVar.f0(message, z);
                break;
        }
    }
}
