// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class naa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nca b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ naa(nca ncaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.c0(message.id);
                ncaVar.h0(message.id, z);
                break;
            case 1:
                ncaVar.c0(message.id);
                ncaVar.h0(message.id, z);
                break;
            default:
                ncaVar.f0(message, z);
                break;
        }
    }
}
