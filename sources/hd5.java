// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hd5 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ m28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hd5(wp7 wp7Var, HashMap hashMap, String str, dv6 dv6Var, long j, int i) {
        this.d = wp7Var;
        this.e = hashMap;
        this.f = str;
        this.g = dv6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        m28 m28Var = this.d;
        switch (b) {
            case 0:
                an.h3(new ru0(tL_error, tLObject, (TwoStepVerificationActivity) m28Var, (e) obj3, this.b, (iv0) obj2, (k10) obj, this.c));
                break;
            default:
                an.h3(new lg((wp7) m28Var, (HashMap) obj3, (String) obj2, tLObject, (dv6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ hd5(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iv0 iv0Var, k10 k10Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = iv0Var;
        this.g = k10Var;
        this.c = i;
    }
}
