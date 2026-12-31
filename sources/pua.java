// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pua implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ nxc c;

    public /* synthetic */ pua(zxa zxaVar, nxc nxcVar, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = nxcVar;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        nxc nxcVar = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                j4h.w(zxaVar.getContext(), "https://fragment.com/gift/" + nxcVar.slug, false);
                break;
            default:
                t11 h = bfVar.h(-1, true, true);
                h.d();
                dje djeVar = new dje();
                djeVar.stargift = zxaVar.u1();
                djeVar.resell_amount = zbi.b(0L);
                ConnectionsManager.getInstance(zxaVar.a).sendRequest(djeVar, new z78((Object) zxaVar, (Object) h, (Object) nxcVar, (byte) 19));
                break;
        }
    }
}
