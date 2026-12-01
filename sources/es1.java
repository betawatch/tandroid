// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
