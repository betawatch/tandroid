// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ hh6(ih6 ih6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                hm.c3(new eh6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                hm.c3(new eh6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
