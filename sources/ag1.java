// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ag1 extends eg1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ zf9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(bg1 bg1Var, Activity activity, rxb rxbVar) {
        super(activity, rxbVar);
        this.L = bg1Var;
        this.a = true;
    }

    @Override // eg1
    public final String getUsernameEditable() {
        byte b = this.K;
        zf9 zf9Var = this.L;
        switch (b) {
            case 0:
                return ((bg1) zf9Var).c.r;
            default:
                n7 n7Var = ((sb2) zf9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(sb2 sb2Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.L = sb2Var;
    }
}
