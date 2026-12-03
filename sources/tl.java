// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl implements am {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm b;

    public /* synthetic */ tl(dm dmVar, byte b) {
        this.a = b;
        this.b = dmVar;
    }

    @Override // am
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        dm dmVar = this.b;
        switch (b) {
            case 0:
                dmVar.e = document;
                dmVar.i(false);
                break;
            default:
                dmVar.e = document;
                dmVar.i(false);
                break;
        }
    }
}
