// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ju1 extends gi2 {
    public final /* synthetic */ yx1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju1(yx1 yx1Var, Context context) {
        super(context);
        this.f = yx1Var;
    }

    @Override // gi2
    public final void a(boolean z) {
        yx1 yx1Var = this.f;
        yx1Var.L5();
        yx1Var.J5();
        yx1Var.M5();
        yx1Var.N5();
        dv1 dv1Var = yx1Var.ec;
        if (dv1Var != null) {
            dv1Var.setTranslationY(yx1Var.ba + getCurrentHeight());
        }
        if (!z) {
            yx1Var.T7();
        } else {
            yx1Var.la = true;
            yx1Var.dd();
        }
    }
}
