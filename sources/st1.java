// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class st1 extends gx1 {
    public final /* synthetic */ zw1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(zw1 zw1Var, Context context, f6c f6cVar, ms1 ms1Var, jn0 jn0Var) {
        super(context, f6cVar, ms1Var, jn0Var);
        this.Q = zw1Var;
    }

    @Override // gx1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Nd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
