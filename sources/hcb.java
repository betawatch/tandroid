// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hcb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdb b;

    public /* synthetic */ hcb(pdb pdbVar, byte b) {
        this.a = b;
        this.b = pdbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pdb pdbVar = this.b;
        switch (b) {
            case 0:
                pdbVar.i0(tLObject);
                break;
            default:
                pdbVar.j0(tLObject);
                break;
        }
    }
}
