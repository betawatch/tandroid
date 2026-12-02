// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv5 b;

    public /* synthetic */ tv5(wv5 wv5Var, byte b) {
        this.a = b;
        this.b = wv5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wv5 wv5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new uv5(wv5Var, tL_error, tLObject, (byte) 0));
                break;
            default:
                gl.d3(new tj5(wv5Var, tL_error, (byte) 11));
                break;
        }
    }
}
