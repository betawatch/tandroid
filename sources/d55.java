// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d55 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ as7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ d55(ah7 ah7Var, HashMap hashMap, String str, bm6 bm6Var, long j, int i) {
        this.d = ah7Var;
        this.e = hashMap;
        this.f = str;
        this.g = bm6Var;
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
                pl.e3(new zs0(tL_error, tLObject, (TwoStepVerificationActivity) as7Var, (e) obj3, this.b, (pt0) obj2, (vz) obj, this.c));
                break;
            default:
                pl.e3(new ye((ah7) as7Var, (HashMap) obj3, (String) obj2, tLObject, (bm6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ d55(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, pt0 pt0Var, vz vzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = pt0Var;
        this.g = vzVar;
        this.c = i;
    }
}
