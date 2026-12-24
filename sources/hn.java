// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn implements on {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn b;

    public /* synthetic */ hn(rn rnVar, byte b) {
        this.a = b;
        this.b = rnVar;
    }

    @Override // on
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        rn rnVar = this.b;
        switch (b) {
            case 0:
                rnVar.e = document;
                rnVar.i(false);
                break;
            default:
                rnVar.e = document;
                rnVar.i(false);
                break;
        }
    }
}
