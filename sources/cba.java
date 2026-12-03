// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class cba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cda b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ cba(cda cdaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.c0(message.id);
                cdaVar.h0(message.id, z);
                break;
            case 1:
                cdaVar.c0(message.id);
                cdaVar.h0(message.id, z);
                break;
            default:
                cdaVar.f0(message, z);
                break;
        }
    }
}
