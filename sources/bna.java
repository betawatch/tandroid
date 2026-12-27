// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ bna(xoa xoaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.c0(message.id);
                xoaVar.h0(message.id, z);
                break;
            case 1:
                xoaVar.c0(message.id);
                xoaVar.h0(message.id, z);
                break;
            default:
                xoaVar.f0(message, z);
                break;
        }
    }
}
