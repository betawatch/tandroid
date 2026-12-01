// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i45 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i45(fg7 fg7Var, HashMap hashMap, String str, gl6 gl6Var, long j, int i) {
        this.d = fg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = gl6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        jr7 jr7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new ms0(tL_error, tLObject, (TwoStepVerificationActivity) jr7Var, (e) obj3, this.b, (ct0) obj2, (hz) obj, this.c));
                break;
            default:
                gl.d3(new pe((fg7) jr7Var, (HashMap) obj3, (String) obj2, tLObject, (gl6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ i45(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ct0 ct0Var, hz hzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ct0Var;
        this.g = hzVar;
        this.c = i;
    }
}
