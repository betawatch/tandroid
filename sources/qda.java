// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qda(qfa qfaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.c0(message.id);
                qfaVar.h0(message.id, z);
                break;
            case 1:
                qfaVar.c0(message.id);
                qfaVar.h0(message.id, z);
                break;
            default:
                qfaVar.f0(message, z);
                break;
        }
    }
}
