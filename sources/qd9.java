// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qd9 extends lp4 {
    public final /* synthetic */ vd9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd9(vd9 vd9Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.b0 = vd9Var;
    }

    @Override // lp4
    public final int getAdditionalHeight() {
        za7 za7Var;
        vd9 vd9Var = this.b0;
        if (vd9Var.L.isEmpty() || (za7Var = vd9Var.N) == null) {
            return 0;
        }
        return nm.M(8.0f) + za7Var.getMeasuredHeight();
    }
}
