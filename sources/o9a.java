// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ o9a(kba kbaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                kbaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                kbaVar.c0(message.id);
                kbaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                kbaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
