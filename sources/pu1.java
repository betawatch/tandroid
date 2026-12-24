// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pu1 extends fy1 {
    public final /* synthetic */ yx1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(yx1 yx1Var, Context context, h8c h8cVar, kt1 kt1Var, ko0 ko0Var) {
        super(context, h8cVar, kt1Var, ko0Var);
        this.Q = yx1Var;
    }

    @Override // fy1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Rd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
