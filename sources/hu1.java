// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hu1 extends xx1 {
    public final /* synthetic */ qx1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(qx1 qx1Var, Context context, bqd bqdVar, dt1 dt1Var, go0 go0Var) {
        super(context, bqdVar, dt1Var, go0Var);
        this.Q = qx1Var;
    }

    @Override // xx1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Sd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
