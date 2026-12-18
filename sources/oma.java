// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ oma(noa noaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.c0(message.id);
                noaVar.h0(message.id, z);
                break;
            case 1:
                noaVar.c0(message.id);
                noaVar.h0(message.id, z);
                break;
            default:
                noaVar.f0(message, z);
                break;
        }
    }
}
