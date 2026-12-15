// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class at1 extends nw1 {
    public final /* synthetic */ gw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(gw1 gw1Var, Context context, ayb aybVar, sr1 sr1Var, tm0 tm0Var) {
        super(context, aybVar, sr1Var, tm0Var);
        this.N = gw1Var;
    }

    @Override // nw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Jd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
