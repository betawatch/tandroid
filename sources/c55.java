// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class c55 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ as7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ c55(zg7 zg7Var, HashMap hashMap, String str, am6 am6Var, long j, int i) {
        this.d = zg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = am6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new ys0(tL_error, tLObject, (TwoStepVerificationActivity) as7Var, (e) obj3, this.b, (ot0) obj2, (uz) obj, this.c));
                break;
            default:
                ol.d3(new xe((zg7) as7Var, (HashMap) obj3, (String) obj2, tLObject, (am6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ c55(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ot0 ot0Var, uz uzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ot0Var;
        this.g = uzVar;
        this.c = i;
    }
}
