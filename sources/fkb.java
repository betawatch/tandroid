// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fkb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ llb b;

    public /* synthetic */ fkb(llb llbVar, byte b) {
        this.a = b;
        this.b = llbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        llb llbVar = this.b;
        switch (b) {
            case 0:
                llbVar.p0(tLObject);
                break;
            default:
                llbVar.q0(tLObject);
                break;
        }
    }
}
