// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sh1 extends wh1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ to9 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh1(th1 th1Var, Activity activity, h8c h8cVar) {
        super(activity, h8cVar);
        this.P = th1Var;
        this.a = true;
    }

    @Override // wh1
    public final String getUsernameEditable() {
        byte b = this.O;
        to9 to9Var = this.P;
        switch (b) {
            case 0:
                return ((th1) to9Var).c.r;
            default:
                n7 n7Var = ((wd2) to9Var).c.l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh1(wd2 wd2Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.P = wd2Var;
    }
}
