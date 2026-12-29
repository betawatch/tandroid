// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qd7 extends sz3 {
    public final int[] R;
    public final /* synthetic */ be7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd7(be7 be7Var, pd7 pd7Var, int i) {
        super(i, pd7Var);
        this.S = be7Var;
        this.R = new int[2];
    }

    @Override // sz3
    public final void g(rz3 rz3Var) {
        be7 be7Var = this.S;
        wd7 wd7Var = be7Var.N;
        if (rz3Var != null) {
            if (be7Var.o0 != null) {
                rz3Var.c = true;
                float f = (sz3.f() * nm.p) / 1.3f;
                float f2 = f / 3.0f;
                rz3Var.d = f2;
                rz3Var.e = f2;
                rz3Var.a = Utilities.i(be7Var.o0.right - (0.75f * f), nm.q.x - f, 0.0f);
                rz3Var.b = be7Var.o0.bottom - (f / 2.0f);
                return;
            }
            pd2 pd2Var = be7Var.T;
            if (pd2Var == null || !pd2Var.isAttachedToWindow() || be7Var.T.getMessageObject() == null || be7Var.T.getMessageObject().j1() != be7Var.U) {
                return;
            }
            be7Var.T.getLocationOnScreen(this.R);
            rz3Var.c = true;
            float f3 = (sz3.f() * nm.p) / 1.3f;
            float f4 = f3 / 3.0f;
            rz3Var.d = f4;
            rz3Var.e = f4;
            float f5 = f3 / 2.0f;
            rz3Var.a = Utilities.i(((wd7Var.getScaleX() * be7Var.T.getTimeX()) + r9[0]) - f5, nm.q.x - f3, 0.0f);
            rz3Var.b = ((wd7Var.getScaleY() * be7Var.T.getTimeY()) + r9[1]) - f5;
        }
    }
}
