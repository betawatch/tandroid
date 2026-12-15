// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class at1 extends nw1 {
    public final /* synthetic */ gw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(gw1 gw1Var, Context context, cyb cybVar, sr1 sr1Var, tm0 tm0Var) {
        super(context, cybVar, sr1Var, tm0Var);
        this.N = gw1Var;
    }

    @Override // nw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Jd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
