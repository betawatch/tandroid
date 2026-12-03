// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ jj6(kj6 kj6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = kj6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new gj6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                ol.d3(new gj6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
