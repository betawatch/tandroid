// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bf1 extends ff1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ tb9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(cf1 cf1Var, Activity activity, atb atbVar) {
        super(activity, atbVar);
        this.L = cf1Var;
        this.a = true;
    }

    @Override // ff1
    public final String getUsernameEditable() {
        byte b = this.K;
        tb9 tb9Var = this.L;
        switch (b) {
            case 0:
                return ((cf1) tb9Var).c.r;
            default:
                l7 l7Var = ((ua2) tb9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(ua2 ua2Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.L = ua2Var;
    }
}
