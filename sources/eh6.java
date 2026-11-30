// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ eh6(nh6 nh6Var, String str, byte b) {
        this.a = b;
        this.b = nh6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        nh6 nh6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new gh6(nh6Var, tL_error, str, tLObject));
                break;
            default:
                hl.d3(new gh6(nh6Var, tL_error, tLObject, str));
                break;
        }
    }
}
