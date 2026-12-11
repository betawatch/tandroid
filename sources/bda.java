// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class bda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ifa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ bda(ifa ifaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                ifaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
