// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ ut6(cu6 cu6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = cu6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                byte b = 3;
                cu6 cu6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        an.h3(new dt6(cu6Var, tL_error, b));
                        break;
                    }
                } else {
                    an.h3(new rt6(cu6Var, this.c, tLObject, (byte) 3));
                    break;
                }
                break;
            default:
                an.h3(new oi5((Object) this.b, (Object) tL_error, (Object) this.c, (Object) tLObject, (byte) 17));
                break;
        }
    }
}
