// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
