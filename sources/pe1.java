// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pe1 extends te1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ k99 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe1(qe1 qe1Var, Activity activity, kqb kqbVar) {
        super(activity, kqbVar);
        this.L = qe1Var;
        this.a = true;
    }

    @Override // te1
    public final String getUsernameEditable() {
        byte b = this.K;
        k99 k99Var = this.L;
        switch (b) {
            case 0:
                return ((qe1) k99Var).c.r;
            default:
                l7 l7Var = ((z92) k99Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe1(z92 z92Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.L = z92Var;
    }
}
