// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class id5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ id5(kq7 kq7Var, HashMap hashMap, String str, fv6 fv6Var, long j, int i) {
        this.d = kq7Var;
        this.e = hashMap;
        this.f = str;
        this.g = fv6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                an.h3(new ru0(tL_error, tLObject, (TwoStepVerificationActivity) a38Var, (e) obj3, this.b, (iv0) obj2, (k10) obj, this.c));
                break;
            default:
                an.h3(new lg((kq7) a38Var, (HashMap) obj3, (String) obj2, tLObject, (fv6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ id5(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iv0 iv0Var, k10 k10Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = iv0Var;
        this.g = k10Var;
        this.c = i;
    }
}
