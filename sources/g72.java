// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
