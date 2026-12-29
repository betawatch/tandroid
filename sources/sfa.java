// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ sfa(oha ohaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.c0(message.id);
                ohaVar.h0(message.id, z);
                break;
            case 1:
                ohaVar.c0(message.id);
                ohaVar.h0(message.id, z);
                break;
            default:
                ohaVar.f0(message, z);
                break;
        }
    }
}
