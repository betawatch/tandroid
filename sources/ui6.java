// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ ui6(dj6 dj6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                dj6 dj6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        hl.d3(new f66(dj6Var, tL_error, (byte) 20));
                        break;
                    }
                } else {
                    hl.d3(new ou5(dj6Var, this.c, tLObject, (byte) 28));
                    break;
                }
                break;
            default:
                hl.d3(new h85(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
