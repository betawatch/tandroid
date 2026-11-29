// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nf1 extends rf1 {
    public final /* synthetic */ byte K = 0;
    public final /* synthetic */ t99 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf1(of1 of1Var, Activity activity, wqb wqbVar) {
        super(activity, wqbVar);
        this.L = of1Var;
        this.a = true;
    }

    @Override // rf1
    public final String getUsernameEditable() {
        byte b = this.K;
        t99 t99Var = this.L;
        switch (b) {
            case 0:
                return ((of1) t99Var).c.r;
            default:
                l7 l7Var = ((wa2) t99Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf1(wa2 wa2Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.L = wa2Var;
    }
}
