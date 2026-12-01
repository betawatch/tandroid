// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class es1 extends uv1 {
    public final /* synthetic */ ov1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(ov1 ov1Var, Context context, ysb ysbVar, yq1 yq1Var, wl0 wl0Var) {
        super(context, ysbVar, yq1Var, wl0Var);
        this.N = ov1Var;
    }

    @Override // uv1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Bd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
