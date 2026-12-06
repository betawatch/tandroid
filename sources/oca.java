// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class oca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vea b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ oca(vea veaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                veaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
