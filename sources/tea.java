// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tea(tga tgaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.c0(message.id);
                tgaVar.h0(message.id, z);
                break;
            case 1:
                tgaVar.c0(message.id);
                tgaVar.h0(message.id, z);
                break;
            default:
                tgaVar.f0(message, z);
                break;
        }
    }
}
