// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g92 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n92 b;

    public /* synthetic */ g92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new qn1(n92Var, tL_error, tLObject));
                break;
            case 1:
                hl.d3(new i92(n92Var, (byte) 1));
                break;
            default:
                n92Var.getClass();
                hl.d3(new i92(n92Var, (byte) 4));
                break;
        }
    }
}
