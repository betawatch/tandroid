// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ag1 extends eg1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ dg9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(bg1 bg1Var, Activity activity, ayb aybVar) {
        super(activity, aybVar);
        this.L = bg1Var;
        this.a = true;
    }

    @Override // eg1
    public final String getUsernameEditable() {
        byte b = this.K;
        dg9 dg9Var = this.L;
        switch (b) {
            case 0:
                return ((bg1) dg9Var).c.r;
            default:
                n7 n7Var = ((sb2) dg9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(sb2 sb2Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.L = sb2Var;
    }
}
