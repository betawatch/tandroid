// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bk1 extends wd9 {
    public final /* synthetic */ fk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk1(fk1 fk1Var, Activity activity, hvb hvbVar, jk1 jk1Var) {
        super(activity, hvbVar, jk1Var);
        this.d0 = fk1Var;
    }

    @Override // mqc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
