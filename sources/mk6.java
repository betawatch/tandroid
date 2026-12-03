// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ mk6(vk6 vk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = vk6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                vk6 vk6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        ol.d3(new x96(vk6Var, tL_error, (byte) 19));
                        break;
                    }
                } else {
                    ol.d3(new pw5(vk6Var, this.c, tLObject, (byte) 27));
                    break;
                }
                break;
            default:
                ol.d3(new z95(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
