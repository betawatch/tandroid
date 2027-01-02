// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p45 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ p45(rd7 rd7Var, HashMap hashMap, String str, xj6 xj6Var, long j, int i) {
        this.d = rd7Var;
        this.e = hashMap;
        this.f = str;
        this.g = xj6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new ft0(bvbVar, tLObject, (TwoStepVerificationActivity) fq7Var, (e) obj3, this.b, (ut0) obj2, (s00) obj, this.c));
                break;
            default:
                pm.h3(new mg((rd7) fq7Var, (HashMap) obj3, (String) obj2, tLObject, (xj6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ p45(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ut0 ut0Var, s00 s00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ut0Var;
        this.g = s00Var;
        this.c = i;
    }
}
