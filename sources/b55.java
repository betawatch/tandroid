// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b55 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b55(yg7 yg7Var, HashMap hashMap, String str, zl6 zl6Var, long j, int i) {
        this.d = yg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = zl6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new ys0(tL_error, tLObject, (TwoStepVerificationActivity) zr7Var, (e) obj3, this.b, (ot0) obj2, (uz) obj, this.c));
                break;
            default:
                ol.d3(new xe((yg7) zr7Var, (HashMap) obj3, (String) obj2, tLObject, (zl6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ b55(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ot0 ot0Var, uz uzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ot0Var;
        this.g = uzVar;
        this.c = i;
    }
}
