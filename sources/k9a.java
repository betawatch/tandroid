// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ k9a(kba kbaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.c0(message.id);
                kbaVar.h0(message.id, z);
                break;
            case 1:
                kbaVar.c0(message.id);
                kbaVar.h0(message.id, z);
                break;
            default:
                kbaVar.f0(message, z);
                break;
        }
    }
}
