// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bf1 extends ff1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ sb9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(cf1 cf1Var, Activity activity, ysb ysbVar) {
        super(activity, ysbVar);
        this.L = cf1Var;
        this.a = true;
    }

    @Override // ff1
    public final String getUsernameEditable() {
        byte b = this.K;
        sb9 sb9Var = this.L;
        switch (b) {
            case 0:
                return ((cf1) sb9Var).c.r;
            default:
                l7 l7Var = ((ua2) sb9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(ua2 ua2Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.L = ua2Var;
    }
}
