// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class k8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ k8a(jaa jaaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.c0(message.id);
                jaaVar.h0(message.id, z);
                break;
            case 1:
                jaaVar.c0(message.id);
                jaaVar.h0(message.id, z);
                break;
            default:
                jaaVar.f0(message, z);
                break;
        }
    }
}
