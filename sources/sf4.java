// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg4 b;

    public /* synthetic */ sf4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new hy3(qg4Var, tLObject, (byte) 28));
                break;
            default:
                qg4Var.getClass();
                hl.d3(new uf4(qg4Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
