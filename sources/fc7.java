// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fc7 extends hy3 {
    public final int[] O;
    public final /* synthetic */ pc7 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc7(pc7 pc7Var, ec7 ec7Var, int i) {
        super(i, ec7Var);
        this.P = pc7Var;
        this.O = new int[2];
    }

    @Override // hy3
    public final void g(gy3 gy3Var) {
        pc7 pc7Var = this.P;
        lc7 lc7Var = pc7Var.K;
        if (gy3Var != null) {
            if (pc7Var.l0 != null) {
                gy3Var.c = true;
                float f = (hy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                gy3Var.d = f2;
                gy3Var.e = f2;
                gy3Var.a = Utilities.i(pc7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                gy3Var.b = pc7Var.l0.bottom - (f / 2.0f);
                return;
            }
            vd2 vd2Var = pc7Var.Q;
            if (vd2Var == null || !vd2Var.isAttachedToWindow() || pc7Var.Q.getMessageObject() == null || pc7Var.Q.getMessageObject().f1() != pc7Var.R) {
                return;
            }
            pc7Var.Q.getLocationOnScreen(this.O);
            gy3Var.c = true;
            float f3 = (hy3.f() * bm.p) / 1.3f;
            float f4 = f3 / 3.0f;
            gy3Var.d = f4;
            gy3Var.e = f4;
            float f5 = f3 / 2.0f;
            gy3Var.a = Utilities.i(((lc7Var.getScaleX() * pc7Var.Q.getTimeX()) + r9[0]) - f5, bm.q.x - f3, 0.0f);
            gy3Var.b = ((lc7Var.getScaleY() * pc7Var.Q.getTimeY()) + r9[1]) - f5;
        }
    }
}
