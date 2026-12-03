// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pf1 extends tf1 {
    public final /* synthetic */ byte K = 1;
    public final /* synthetic */ lc9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf1(qf1 qf1Var, Activity activity, stb stbVar) {
        super(activity, stbVar);
        this.L = qf1Var;
        this.a = true;
    }

    @Override // tf1
    public final String getUsernameEditable() {
        byte b = this.K;
        lc9 lc9Var = this.L;
        switch (b) {
            case 0:
                return ((qf1) lc9Var).c.r;
            default:
                l7 l7Var = ((ib2) lc9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf1(ib2 ib2Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.L = ib2Var;
    }
}
