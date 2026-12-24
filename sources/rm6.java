// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ rm6(sm6 sm6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = sm6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.g3(new om6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                bm.g3(new om6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
