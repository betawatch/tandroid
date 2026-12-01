// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class p97 extends dx3 {
    public final int[] O;
    public final /* synthetic */ z97 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p97(z97 z97Var, o97 o97Var, int i) {
        super(i, o97Var);
        this.P = z97Var;
        this.O = new int[2];
    }

    @Override // dx3
    public final void g(cx3 cx3Var) {
        z97 z97Var = this.P;
        v97 v97Var = z97Var.K;
        if (cx3Var != null) {
            if (z97Var.l0 != null) {
                cx3Var.c = true;
                float f = (dx3.f() * gl.p) / 1.3f;
                float f2 = f / 3.0f;
                cx3Var.d = f2;
                cx3Var.e = f2;
                cx3Var.a = Utilities.i(z97Var.l0.right - (0.75f * f), gl.q.x - f, 0.0f);
                cx3Var.b = z97Var.l0.bottom - (f / 2.0f);
                return;
            }
            yc2 yc2Var = z97Var.Q;
            if (yc2Var == null || !yc2Var.isAttachedToWindow() || z97Var.Q.getMessageObject() == null || z97Var.Q.getMessageObject().e1() != z97Var.R) {
                return;
            }
            z97Var.Q.getLocationOnScreen(this.O);
            cx3Var.c = true;
            float f3 = (dx3.f() * gl.p) / 1.3f;
            float f4 = f3 / 3.0f;
            cx3Var.d = f4;
            cx3Var.e = f4;
            float f5 = f3 / 2.0f;
            cx3Var.a = Utilities.i(((v97Var.getScaleX() * z97Var.Q.getTimeX()) + r9[0]) - f5, gl.q.x - f3, 0.0f);
            cx3Var.b = ((v97Var.getScaleY() * z97Var.Q.getTimeY()) + r9[1]) - f5;
        }
    }
}
