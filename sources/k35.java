// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k35 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ hq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ k35(ef7 ef7Var, HashMap hashMap, String str, ik6 ik6Var, long j, int i) {
        this.d = ef7Var;
        this.e = hashMap;
        this.f = str;
        this.g = ik6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                hl.d3(new as0(tL_error, tLObject, (TwoStepVerificationActivity) hq7Var, (e) obj3, this.b, (qs0) obj2, (vy) obj, this.c));
                break;
            default:
                hl.d3(new qe((ef7) hq7Var, (HashMap) obj3, (String) obj2, tLObject, (ik6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ k35(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, qs0 qs0Var, vy vyVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = qs0Var;
        this.g = vyVar;
        this.c = i;
    }
}
