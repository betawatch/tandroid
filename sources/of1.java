// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class of1 extends sf1 {
    public final /* synthetic */ byte K = 1;
    public final /* synthetic */ kc9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of1(pf1 pf1Var, Activity activity, rtb rtbVar) {
        super(activity, rtbVar);
        this.L = pf1Var;
        this.a = true;
    }

    @Override // sf1
    public final String getUsernameEditable() {
        byte b = this.K;
        kc9 kc9Var = this.L;
        switch (b) {
            case 0:
                return ((pf1) kc9Var).c.r;
            default:
                l7 l7Var = ((hb2) kc9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of1(hb2 hb2Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.L = hb2Var;
    }
}
