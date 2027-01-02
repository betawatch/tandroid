// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class lf1 extends of1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ z79 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf1(xc xcVar, Activity activity, ave aveVar) {
        super(activity, aveVar);
        this.P = xcVar;
        this.a = true;
    }

    @Override // of1
    public final String getUsernameEditable() {
        byte b = this.O;
        z79 z79Var = this.P;
        switch (b) {
            case 0:
                return ((sf1) ((xc) z79Var).d).r;
            default:
                n7 n7Var = ((l92) ((xc) z79Var).d).l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf1(xc xcVar, Context context, ave aveVar) {
        super(context, aveVar);
        this.P = xcVar;
    }
}
