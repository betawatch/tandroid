// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ sj6(bk6 bk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bk6 bk6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        gl.d3(new d96(bk6Var, tL_error, (byte) 19));
                        break;
                    }
                } else {
                    gl.d3(new vv5(bk6Var, this.c, tLObject, (byte) 27));
                    break;
                }
                break;
            default:
                gl.d3(new f95(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
