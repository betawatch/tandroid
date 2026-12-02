// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ oi6(pi6 pi6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = pi6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new li6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                gl.d3(new li6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
