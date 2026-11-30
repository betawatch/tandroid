// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ c9a(kba kbaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.getMessagesController().Y3(updates, false);
                break;
            default:
                kbaVar.getMessagesController().Y3(updates, false);
                break;
        }
    }
}
