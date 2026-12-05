// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ks7 extends ibc {
    public final /* synthetic */ ls7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks7(ls7 ls7Var, Activity activity, hvb hvbVar) {
        super(activity, hvbVar);
        this.x = ls7Var;
    }

    @Override // ibc, evb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(lvb.v0(lvb.L6, this.x.getResourceProvider()));
    }
}
