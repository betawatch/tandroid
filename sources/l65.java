// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class l65 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ss7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ l65(gg7 gg7Var, HashMap hashMap, String str, bm6 bm6Var, long j, int i) {
        this.d = gg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = bm6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new it0(jxbVar, tLObject, (TwoStepVerificationActivity) ss7Var, (e) obj3, this.b, (xt0) obj2, (t00) obj, this.c));
                break;
            default:
                pm.h3(new jg((gg7) ss7Var, (HashMap) obj3, (String) obj2, tLObject, (bm6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ l65(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, xt0 xt0Var, t00 t00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = xt0Var;
        this.g = t00Var;
        this.c = i;
    }
}
