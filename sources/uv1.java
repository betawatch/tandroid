// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uv1 extends ir0 {
    public final /* synthetic */ yv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv1(yv1 yv1Var, Context context, int i, bqd bqdVar) {
        super(i, bqdVar, context);
        this.f = yv1Var;
    }

    @Override // ir0
    public final int getSideMenuWidth() {
        qx1 qx1Var = this.f.U;
        int i = qx1.Yd;
        return qx1Var.x7();
    }
}
