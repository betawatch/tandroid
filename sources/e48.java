// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e48 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j58 b;

    public /* synthetic */ e48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                j58Var.getClass();
                gl.d3(new zg7(j58Var, tL_error, tLObject, (byte) 21));
                break;
            case 1:
                j58Var.getClass();
                gl.d3(new cp7(j58Var, tL_error, (byte) 26));
                break;
            case 2:
                j58Var.getClass();
                gl.d3(new a48(j58Var, (byte) 5));
                break;
            default:
                gl.d3(new cp7(j58Var, tLObject, (byte) 25));
                break;
        }
    }
}
