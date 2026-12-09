// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ct1 extends qw1 {
    public final /* synthetic */ kw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(kw1 kw1Var, Context context, iwb iwbVar, wr1 wr1Var, sm0 sm0Var) {
        super(context, iwbVar, wr1Var, sm0Var);
        this.N = kw1Var;
    }

    @Override // qw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Gd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
