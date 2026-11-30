// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;

    public /* synthetic */ rw0(sw0 sw0Var, byte b) {
        this.a = b;
        this.b = sw0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sw0 sw0Var = this.b;
        switch (b) {
            case 0:
                xw0 xw0Var = sw0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ef7.s1(xw0Var.I).Y3((TLRPC.TL_updates) tLObject, false);
                }
                hl.d3(new wv0(xw0Var, (byte) 16));
                break;
            default:
                hl.d3(new tu0(sw0Var, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
