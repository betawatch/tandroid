// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ mn6(un6 un6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = un6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                un6 un6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        nm.h3(new vm6((Object) un6Var, (Object) tL_error, (byte) 3));
                        break;
                    }
                } else {
                    nm.h3(new in6(un6Var, this.c, tLObject, (byte) 2));
                    break;
                }
                break;
            default:
                nm.h3(new ke5((Object) this.b, (Object) tL_error, (Object) this.c, (Object) tLObject, (byte) 17));
                break;
        }
    }
}
