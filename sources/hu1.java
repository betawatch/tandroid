// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hu1 extends kq0 {
    public final /* synthetic */ lu1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(lu1 lu1Var, Context context, int i, ule uleVar) {
        super(i, uleVar, context);
        this.f = lu1Var;
    }

    @Override // kq0
    public final int getSideMenuWidth() {
        yv1 yv1Var = this.f.U;
        int i = yv1.Yd;
        return yv1Var.x7();
    }
}
