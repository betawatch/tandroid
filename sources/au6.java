// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ au6(iu6 iu6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                byte b = 3;
                iu6 iu6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        cn.g3(new kt6(iu6Var, tL_error, b));
                        break;
                    }
                } else {
                    cn.g3(new yt6(iu6Var, this.c, tLObject, (byte) 3));
                    break;
                }
                break;
            default:
                cn.g3(new xi5((Object) this.b, (Object) tL_error, (Object) this.c, (Object) tLObject, (byte) 17));
                break;
        }
    }
}
