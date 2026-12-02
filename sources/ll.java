// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
