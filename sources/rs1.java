// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rs1 extends pf2 {
    public final /* synthetic */ yv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(yv1 yv1Var, Context context) {
        super(context);
        this.f = yv1Var;
    }

    @Override // pf2
    public final void a(boolean z) {
        yv1 yv1Var = this.f;
        yv1Var.M5();
        yv1Var.K5();
        yv1Var.N5();
        yv1Var.O5();
        kt1 kt1Var = yv1Var.fc;
        if (kt1Var != null) {
            kt1Var.setTranslationY(yv1Var.ca + getCurrentHeight());
        }
        if (!z) {
            yv1Var.W7();
        } else {
            yv1Var.ma = true;
            yv1Var.jd();
        }
    }
}
