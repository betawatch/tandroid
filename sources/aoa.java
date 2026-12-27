// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class aoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ aoa(wpa wpaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.c0(message.id);
                wpaVar.h0(message.id, z);
                break;
            case 1:
                wpaVar.c0(message.id);
                wpaVar.h0(message.id, z);
                break;
            default:
                wpaVar.f0(message, z);
                break;
        }
    }
}
