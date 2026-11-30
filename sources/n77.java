// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n77 extends cw3 {
    public final int[] O;
    public final /* synthetic */ x77 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n77(x77 x77Var, m77 m77Var, int i) {
        super(i, m77Var);
        this.P = x77Var;
        this.O = new int[2];
    }

    @Override // cw3
    public final void g(bw3 bw3Var) {
        x77 x77Var = this.P;
        t77 t77Var = x77Var.K;
        if (bw3Var != null) {
            if (x77Var.l0 != null) {
                bw3Var.c = true;
                float f = (cw3.f() * gl.p) / 1.3f;
                float f2 = f / 3.0f;
                bw3Var.d = f2;
                bw3Var.e = f2;
                bw3Var.a = Utilities.i(x77Var.l0.right - (0.75f * f), gl.q.x - f, 0.0f);
                bw3Var.b = x77Var.l0.bottom - (f / 2.0f);
                return;
            }
            ec2 ec2Var = x77Var.Q;
            if (ec2Var == null || !ec2Var.isAttachedToWindow() || x77Var.Q.getMessageObject() == null || x77Var.Q.getMessageObject().e1() != x77Var.R) {
                return;
            }
            x77Var.Q.getLocationOnScreen(this.O);
            bw3Var.c = true;
            float f3 = (cw3.f() * gl.p) / 1.3f;
            float f4 = f3 / 3.0f;
            bw3Var.d = f4;
            bw3Var.e = f4;
            float f5 = f3 / 2.0f;
            bw3Var.a = Utilities.i(((t77Var.getScaleX() * x77Var.Q.getTimeX()) + r9[0]) - f5, gl.q.x - f3, 0.0f);
            bw3Var.b = ((t77Var.getScaleY() * x77Var.Q.getTimeY()) + r9[1]) - f5;
        }
    }
}
