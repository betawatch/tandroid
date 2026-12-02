// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h45 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ h45(fg7 fg7Var, HashMap hashMap, String str, fl6 fl6Var, long j, int i) {
        this.d = fg7Var;
        this.e = hashMap;
        this.f = str;
        this.g = fl6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new ms0(tL_error, tLObject, (TwoStepVerificationActivity) kr7Var, (e) obj3, this.b, (ct0) obj2, (hz) obj, this.c));
                break;
            default:
                gl.d3(new pe((fg7) kr7Var, (HashMap) obj3, (String) obj2, tLObject, (fl6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ h45(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ct0 ct0Var, hz hzVar, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = ct0Var;
        this.g = hzVar;
        this.c = i;
    }
}
