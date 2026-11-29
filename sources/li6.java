// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ li6(vi6 vi6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = vi6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                vi6 vi6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        hm.c3(new x56(vi6Var, tL_error, (byte) 20));
                        break;
                    }
                } else {
                    hm.c3(new gu5(vi6Var, this.c, tLObject, (byte) 28));
                    break;
                }
                break;
            default:
                hm.c3(new y75(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
