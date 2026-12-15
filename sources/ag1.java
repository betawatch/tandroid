// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ag1 extends eg1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ cg9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(bg1 bg1Var, Activity activity, yxb yxbVar) {
        super(activity, yxbVar);
        this.L = bg1Var;
        this.a = true;
    }

    @Override // eg1
    public final String getUsernameEditable() {
        byte b = this.K;
        cg9 cg9Var = this.L;
        switch (b) {
            case 0:
                return ((bg1) cg9Var).c.r;
            default:
                n7 n7Var = ((sb2) cg9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(sb2 sb2Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.L = sb2Var;
    }
}
