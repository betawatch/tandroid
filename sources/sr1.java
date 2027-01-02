// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sr1 extends ru1 {
    public final /* synthetic */ ku1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(ku1 ku1Var, Context context, ave aveVar, tq1 tq1Var, bn0 bn0Var) {
        super(context, aveVar, tq1Var, bn0Var);
        this.Q = ku1Var;
    }

    @Override // ru1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Sd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
