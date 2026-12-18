// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ug1 extends yg1 {
    public final /* synthetic */ byte N = 1;
    public final /* synthetic */ an9 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug1(vg1 vg1Var, Activity activity, f6c f6cVar) {
        super(activity, f6cVar);
        this.O = vg1Var;
        this.a = true;
    }

    @Override // yg1
    public final String getUsernameEditable() {
        byte b = this.N;
        an9 an9Var = this.O;
        switch (b) {
            case 0:
                return ((vg1) an9Var).c.r;
            default:
                n7 n7Var = ((vc2) an9Var).c.m3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug1(vc2 vc2Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.O = vc2Var;
    }
}
