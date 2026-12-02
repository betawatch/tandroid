// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class es1 extends uv1 {
    public final /* synthetic */ ov1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(ov1 ov1Var, Context context, atb atbVar, yq1 yq1Var, wl0 wl0Var) {
        super(context, atbVar, yq1Var, wl0Var);
        this.N = ov1Var;
    }

    @Override // uv1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Bd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
