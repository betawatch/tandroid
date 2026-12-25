// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qh1 extends uh1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ tn9 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh1(rh1 rh1Var, Activity activity, z6c z6cVar) {
        super(activity, z6cVar);
        this.P = rh1Var;
        this.a = true;
    }

    @Override // uh1
    public final String getUsernameEditable() {
        byte b = this.O;
        tn9 tn9Var = this.P;
        switch (b) {
            case 0:
                return ((rh1) tn9Var).c.r;
            default:
                n7 n7Var = ((vd2) tn9Var).c.l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh1(vd2 vd2Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.P = vd2Var;
    }
}
