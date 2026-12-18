// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ec5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ r18 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ec5(ep7 ep7Var, HashMap hashMap, String str, cu6 cu6Var, long j, int i) {
        this.d = ep7Var;
        this.e = hashMap;
        this.f = str;
        this.g = cu6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                cm.f3(new xt0(tL_error, tLObject, (TwoStepVerificationActivity) r18Var, (e) obj3, this.b, (nu0) obj2, (m00) obj, this.c));
                break;
            default:
                cm.f3(new mf((ep7) r18Var, (HashMap) obj3, (String) obj2, tLObject, (cu6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ ec5(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, nu0 nu0Var, m00 m00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = nu0Var;
        this.g = m00Var;
        this.c = i;
    }
}
