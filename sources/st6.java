// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ st6(au6 au6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = au6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                byte b = 3;
                au6 au6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        an.h3(new bt6(au6Var, tL_error, b));
                        break;
                    }
                } else {
                    an.h3(new pt6(au6Var, this.c, tLObject, (byte) 3));
                    break;
                }
                break;
            default:
                an.h3(new mi5((Object) this.b, (Object) tL_error, (Object) this.c, (Object) tLObject, (byte) 17));
                break;
        }
    }
}
