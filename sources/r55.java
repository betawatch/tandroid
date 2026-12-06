// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class r55 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ut7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ r55(qh7 qh7Var, HashMap hashMap, String str, qm6 qm6Var, long j, int i) {
        this.d = qh7Var;
        this.e = hashMap;
        this.f = str;
        this.g = qm6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                ul.e3(new et0(tL_error, tLObject, (TwoStepVerificationActivity) ut7Var, (e) obj3, this.b, (ut0) obj2, (a00) obj, this.c));
                break;
            default:
                ul.e3(new ef((qh7) ut7Var, (HashMap) obj3, (String) obj2, tLObject, (qm6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ r55(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ut0 ut0Var, a00 a00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ut0Var;
        this.g = a00Var;
        this.c = i;
    }
}
