// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iu1 extends yx1 {
    public final /* synthetic */ rx1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu1(rx1 rx1Var, Context context, krd krdVar, et1 et1Var, go0 go0Var) {
        super(context, krdVar, et1Var, go0Var);
        this.Q = rx1Var;
    }

    @Override // yx1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Sd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
