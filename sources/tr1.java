// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tr1 extends iv1 {
    public final /* synthetic */ cv1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(cv1 cv1Var, Context context, kqb kqbVar, mq1 mq1Var, ll0 ll0Var) {
        super(context, kqbVar, mq1Var, ll0Var);
        this.N = cv1Var;
    }

    @Override // iv1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.yd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
