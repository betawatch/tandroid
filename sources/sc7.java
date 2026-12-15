// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sc7 extends vy3 {
    public final int[] O;
    public final /* synthetic */ cd7 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc7(cd7 cd7Var, rc7 rc7Var, int i) {
        super(i, rc7Var);
        this.P = cd7Var;
        this.O = new int[2];
    }

    @Override // vy3
    public final void g(uy3 uy3Var) {
        cd7 cd7Var = this.P;
        yc7 yc7Var = cd7Var.K;
        if (uy3Var != null) {
            if (cd7Var.l0 != null) {
                uy3Var.c = true;
                float f = (vy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                uy3Var.d = f2;
                uy3Var.e = f2;
                uy3Var.a = Utilities.i(cd7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                uy3Var.b = cd7Var.l0.bottom - (f / 2.0f);
                return;
            }
            yd2 yd2Var = cd7Var.Q;
            if (yd2Var == null || !yd2Var.isAttachedToWindow() || cd7Var.Q.getMessageObject() == null || cd7Var.Q.getMessageObject().f1() != cd7Var.R) {
                return;
            }
            cd7Var.Q.getLocationOnScreen(this.O);
            uy3Var.c = true;
            float f3 = (vy3.f() * bm.p) / 1.3f;
            float f4 = f3 / 3.0f;
            uy3Var.d = f4;
            uy3Var.e = f4;
            float f5 = f3 / 2.0f;
            uy3Var.a = Utilities.i(((yc7Var.getScaleX() * cd7Var.Q.getTimeX()) + r9[0]) - f5, bm.q.x - f3, 0.0f);
            uy3Var.b = ((yc7Var.getScaleY() * cd7Var.Q.getTimeY()) + r9[1]) - f5;
        }
    }
}
