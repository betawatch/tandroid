// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class rf1 extends uf1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ qb9 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf1(xc xcVar, Activity activity, wue wueVar) {
        super(activity, wueVar);
        this.P = xcVar;
        this.a = true;
    }

    @Override // uf1
    public final String getUsernameEditable() {
        byte b = this.O;
        qb9 qb9Var = this.P;
        switch (b) {
            case 0:
                return ((yf1) ((xc) qb9Var).d).r;
            default:
                n7 n7Var = ((fa2) ((xc) qb9Var).d).l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf1(xc xcVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.P = xcVar;
    }
}
