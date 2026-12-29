// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class g95 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ax7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ g95(mk7 mk7Var, HashMap hashMap, String str, sp6 sp6Var, long j, int i) {
        this.d = mk7Var;
        this.e = hashMap;
        this.f = str;
        this.g = sp6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new tt0(tL_error, tLObject, (TwoStepVerificationActivity) ax7Var, (e) obj3, this.b, (iu0) obj2, (v00) obj, this.c));
                break;
            default:
                nm.h3(new ig((mk7) ax7Var, (HashMap) obj3, (String) obj2, tLObject, (sp6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ g95(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iu0 iu0Var, v00 v00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = iu0Var;
        this.g = v00Var;
        this.c = i;
    }
}
