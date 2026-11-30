// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ rh6(sh6 sh6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = sh6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                hl.d3(new oh6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                hl.d3(new oh6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
