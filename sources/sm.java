// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm implements zm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn b;

    public /* synthetic */ sm(cn cnVar, byte b) {
        this.a = b;
        this.b = cnVar;
    }

    @Override // zm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.e = document;
                cnVar.i(false);
                break;
            default:
                cnVar.e = document;
                cnVar.i(false);
                break;
        }
    }
}
