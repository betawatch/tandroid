// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class at1 extends nw1 {
    public final /* synthetic */ gw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(gw1 gw1Var, Context context, yxb yxbVar, sr1 sr1Var, tm0 tm0Var) {
        super(context, yxbVar, sr1Var, tm0Var);
        this.N = gw1Var;
    }

    @Override // nw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Jd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
