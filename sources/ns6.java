// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ ns6(ys6 ys6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ys6 ys6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        cm.f3(new ps6((Object) ys6Var, (Object) tL_error, (byte) 1));
                        break;
                    }
                } else {
                    cm.f3(new qs6(ys6Var, this.c, tLObject, (byte) 0));
                    break;
                }
                break;
            default:
                cm.f3(new yf5(this.b, tL_error, this.c, tLObject, (byte) 19));
                break;
        }
    }
}
