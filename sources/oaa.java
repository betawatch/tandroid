// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class oaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oca b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ oaa(oca ocaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.c0(message.id);
                ocaVar.h0(message.id, z);
                break;
            case 1:
                ocaVar.c0(message.id);
                ocaVar.h0(message.id, z);
                break;
            default:
                ocaVar.f0(message, z);
                break;
        }
    }
}
