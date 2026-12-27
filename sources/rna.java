// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class rna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ rna(wpa wpaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().f4(updates, false);
                break;
            default:
                wpaVar.getMessagesController().f4(updates, false);
                break;
        }
    }
}
