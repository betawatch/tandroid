// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class jda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ifa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ jda(ifa ifaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.c0(message.id);
                ifaVar.h0(message.id, z);
                break;
            case 1:
                ifaVar.c0(message.id);
                ifaVar.h0(message.id, z);
                break;
            default:
                ifaVar.f0(message, z);
                break;
        }
    }
}
