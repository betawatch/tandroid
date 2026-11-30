// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ mg6(ng6 ng6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = ng6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new jg6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                gl.d3(new jg6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
