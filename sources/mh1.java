// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mh1 extends ph1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ on9 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh1(zc zcVar, Activity activity, bqd bqdVar) {
        super(activity, bqdVar);
        this.P = zcVar;
        this.a = true;
    }

    @Override // ph1
    public final String getUsernameEditable() {
        byte b = this.O;
        on9 on9Var = this.P;
        switch (b) {
            case 0:
                return ((th1) ((zc) on9Var).d).r;
            default:
                n7 n7Var = ((od2) ((zc) on9Var).d).l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh1(zc zcVar, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.P = zcVar;
    }
}
