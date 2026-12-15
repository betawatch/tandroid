// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ gn6(pn6 pn6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = pn6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pn6 pn6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        bm.f3(new a86(pn6Var, tL_error, (byte) 24));
                        break;
                    }
                } else {
                    bm.f3(new sz5(pn6Var, this.c, tLObject, (byte) 29));
                    break;
                }
                break;
            default:
                bm.f3(new hb5(this.b, tL_error, this.c, tLObject, (byte) 19));
                break;
        }
    }
}
