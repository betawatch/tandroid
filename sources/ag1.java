// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ag1 extends eg1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ fg9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(bg1 bg1Var, Activity activity, cyb cybVar) {
        super(activity, cybVar);
        this.L = bg1Var;
        this.a = true;
    }

    @Override // eg1
    public final String getUsernameEditable() {
        byte b = this.K;
        fg9 fg9Var = this.L;
        switch (b) {
            case 0:
                return ((bg1) fg9Var).c.r;
            default:
                n7 n7Var = ((sb2) fg9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(sb2 sb2Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.L = sb2Var;
    }
}
