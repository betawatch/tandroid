// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ina implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ina(epa epaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.c0(message.id);
                epaVar.h0(message.id, z);
                break;
            case 1:
                epaVar.c0(message.id);
                epaVar.h0(message.id, z);
                break;
            default:
                epaVar.f0(message, z);
                break;
        }
    }
}
