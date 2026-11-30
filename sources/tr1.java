// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tr1 extends iv1 {
    public final /* synthetic */ cv1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(cv1 cv1Var, Context context, trb trbVar, mq1 mq1Var, ll0 ll0Var) {
        super(context, trbVar, mq1Var, ll0Var);
        this.N = cv1Var;
    }

    @Override // iv1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Bd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
