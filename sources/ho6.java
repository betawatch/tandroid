// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ ho6(po6 po6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = po6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                po6 po6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        nm.h3(new dn6((Object) po6Var, (Object) tL_error, (byte) 5));
                        break;
                    }
                } else {
                    nm.h3(new un6(po6Var, this.c, tLObject, (byte) 3));
                    break;
                }
                break;
            default:
                nm.h3(new me5((Object) this.b, (Object) tL_error, (Object) this.c, (Object) tLObject, (byte) 18));
                break;
        }
    }
}
