// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ ph6(yh6 yh6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = yh6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                yh6 yh6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        gl.d3(new c76(yh6Var, tL_error, (byte) 19));
                        break;
                    }
                } else {
                    gl.d3(new lt5(yh6Var, this.c, tLObject, (byte) 28));
                    break;
                }
                break;
            default:
                gl.d3(new d75(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
