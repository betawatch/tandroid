// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g72 implements n52, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;

    public /* synthetic */ g72(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override // n52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new vl8(messageMedia));
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 1:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                shcVar.a(hdVar.g(i, true, true));
                break;
        }
    }
}
