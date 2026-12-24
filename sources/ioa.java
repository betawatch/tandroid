// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ioa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ioa(eqa eqaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.c0(message.id);
                eqaVar.h0(message.id, z);
                break;
            case 1:
                eqaVar.c0(message.id);
                eqaVar.h0(message.id, z);
                break;
            default:
                eqaVar.f0(message, z);
                break;
        }
    }
}
