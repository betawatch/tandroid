// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eu1 extends er0 {
    public final /* synthetic */ iu1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(iu1 iu1Var, Context context, int i, wqb wqbVar) {
        super(i, wqbVar, context);
        this.M = iu1Var;
    }

    @Override // er0
    public final int getSideMenuWidth() {
        zv1 zv1Var = this.M.R;
        int i = zv1.Dd;
        return zv1Var.o7();
    }
}
