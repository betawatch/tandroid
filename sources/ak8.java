// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak8 implements s78, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk8 b;

    public /* synthetic */ ak8(yk8 yk8Var, byte b) {
        this.a = b;
        this.b = yk8Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        yk8 yk8Var = this.b;
        yk8Var.f0 = J0;
        ik8 ik8Var = yk8Var.h.b;
        int i = J0.a;
        int paddingTop = ik8Var.getPaddingTop();
        t26 t26Var = yk8Var.f0;
        ik8Var.setPadding(i, paddingTop, t26Var.c, an.M(72.0f) + t26Var.d);
        ik8 ik8Var2 = yk8Var.n.b;
        int i2 = yk8Var.f0.a;
        int paddingTop2 = ik8Var2.getPaddingTop();
        t26 t26Var2 = yk8Var.f0;
        ik8Var2.setPadding(i2, paddingTop2, t26Var2.c, an.M(72.0f) + t26Var2.d);
        FrameLayout frameLayout = yk8Var.T;
        t26 t26Var3 = yk8Var.f0;
        frameLayout.setPadding(t26Var3.a, 0, t26Var3.c, t26Var3.d);
        return w9f.b;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        yk8 yk8Var = this.b;
        switch (b) {
            case 1:
                yk8Var.finishFragment();
                break;
            default:
                yk8Var.J0();
                break;
        }
    }
}
