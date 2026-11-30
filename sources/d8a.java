// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class d8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ d8a(eaa eaaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.c0(message.id);
                eaaVar.h0(message.id, z);
                break;
            case 1:
                eaaVar.c0(message.id);
                eaaVar.h0(message.id, z);
                break;
            default:
                eaaVar.f0(message, z);
                break;
        }
    }
}
