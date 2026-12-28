// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class f95 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ uv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ f95(gj7 gj7Var, HashMap hashMap, String str, xo6 xo6Var, long j, int i) {
        this.d = gj7Var;
        this.e = hashMap;
        this.f = str;
        this.g = xo6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new tt0(tL_error, tLObject, (TwoStepVerificationActivity) uv7Var, (e) obj3, this.b, (iu0) obj2, (v00) obj, this.c));
                break;
            default:
                nm.h3(new ig((gj7) uv7Var, (HashMap) obj3, (String) obj2, tLObject, (xo6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ f95(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iu0 iu0Var, v00 v00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = iu0Var;
        this.g = v00Var;
        this.c = i;
    }
}
