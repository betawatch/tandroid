// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b38 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g48 b;

    public /* synthetic */ b38(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                g48Var.getClass();
                hl.d3(new qf7((Object) g48Var, (Object) tL_error, (Object) tLObject, (byte) 22));
                break;
            case 1:
                g48Var.getClass();
                hl.d3(new co7(g48Var, tL_error, (byte) 27));
                break;
            case 2:
                g48Var.getClass();
                hl.d3(new x28(g48Var, (byte) 5));
                break;
            default:
                hl.d3(new co7(g48Var, tLObject, (byte) 26));
                break;
        }
    }
}
