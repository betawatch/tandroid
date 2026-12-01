// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g72 implements n52, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ g72(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // n52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new wl8(messageMedia));
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 1:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                vhcVar.a(hdVar.g(i, true, true));
                break;
        }
    }
}
