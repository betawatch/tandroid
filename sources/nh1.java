// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nh1 extends qh1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ no9 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh1(zc zcVar, Activity activity, krd krdVar) {
        super(activity, krdVar);
        this.P = zcVar;
        this.a = true;
    }

    @Override // qh1
    public final String getUsernameEditable() {
        byte b = this.O;
        no9 no9Var = this.P;
        switch (b) {
            case 0:
                return ((uh1) ((zc) no9Var).d).r;
            default:
                n7 n7Var = ((pd2) ((zc) no9Var).d).l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh1(zc zcVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.P = zcVar;
    }
}
