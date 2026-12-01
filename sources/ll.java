// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll implements sl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl b;

    public /* synthetic */ ll(vl vlVar, byte b) {
        this.a = b;
        this.b = vlVar;
    }

    @Override // sl
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        vl vlVar = this.b;
        switch (b) {
            case 0:
                vlVar.e = document;
                vlVar.i(false);
                break;
            default:
                vlVar.e = document;
                vlVar.i(false);
                break;
        }
    }
}
