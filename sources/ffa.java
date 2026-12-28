// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ffa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ ezc c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ffa(vfa vfaVar, ezc ezcVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = ezcVar;
        this.d = message;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        ezc ezcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().f4(ezcVar, false);
                nm.h3(new zda(vfaVar, message, z, (byte) 0));
                break;
            default:
                vfaVar.getMessagesController().f4(ezcVar, false);
                nm.h3(new zda(vfaVar, message, z, (byte) 1));
                break;
        }
    }
}
