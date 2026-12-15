// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qea(qga qgaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.c0(message.id);
                qgaVar.h0(message.id, z);
                break;
            case 1:
                qgaVar.c0(message.id);
                qgaVar.h0(message.id, z);
                break;
            default:
                qgaVar.f0(message, z);
                break;
        }
    }
}
