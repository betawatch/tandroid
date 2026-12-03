// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7b b;

    public /* synthetic */ h6b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.i0(tLObject);
                break;
            default:
                p7bVar.j0(tLObject);
                break;
        }
    }
}
