// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
