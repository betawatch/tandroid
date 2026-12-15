// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o75 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ov7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ o75(mj7 mj7Var, HashMap hashMap, String str, uo6 uo6Var, long j, int i) {
        this.d = mj7Var;
        this.e = hashMap;
        this.f = str;
        this.g = uo6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new jt0(tL_error, tLObject, (TwoStepVerificationActivity) ov7Var, (e) obj3, this.b, (zt0) obj2, (g00) obj, this.c));
                break;
            default:
                bm.f3(new lf((mj7) ov7Var, (HashMap) obj3, (String) obj2, tLObject, (uo6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ o75(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, zt0 zt0Var, g00 g00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = zt0Var;
        this.g = g00Var;
        this.c = i;
    }
}
