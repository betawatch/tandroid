// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nu1 extends dy1 {
    public final /* synthetic */ wx1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu1(wx1 wx1Var, Context context, z6c z6cVar, it1 it1Var, jo0 jo0Var) {
        super(context, z6cVar, it1Var, jo0Var);
        this.Q = wx1Var;
    }

    @Override // dy1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Rd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
