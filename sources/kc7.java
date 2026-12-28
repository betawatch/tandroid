// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kc7 extends rz3 {
    public final int[] R;
    public final /* synthetic */ vc7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc7(vc7 vc7Var, jc7 jc7Var, int i) {
        super(i, jc7Var);
        this.S = vc7Var;
        this.R = new int[2];
    }

    @Override // rz3
    public final void g(qz3 qz3Var) {
        vc7 vc7Var = this.S;
        qc7 qc7Var = vc7Var.N;
        if (qz3Var != null) {
            if (vc7Var.o0 != null) {
                qz3Var.c = true;
                float f = (rz3.f() * nm.p) / 1.3f;
                float f2 = f / 3.0f;
                qz3Var.d = f2;
                qz3Var.e = f2;
                qz3Var.a = Utilities.i(vc7Var.o0.right - (0.75f * f), nm.q.x - f, 0.0f);
                qz3Var.b = vc7Var.o0.bottom - (f / 2.0f);
                return;
            }
            od2 od2Var = vc7Var.T;
            if (od2Var == null || !od2Var.isAttachedToWindow() || vc7Var.T.getMessageObject() == null || vc7Var.T.getMessageObject().j1() != vc7Var.U) {
                return;
            }
            vc7Var.T.getLocationOnScreen(this.R);
            qz3Var.c = true;
            float f3 = (rz3.f() * nm.p) / 1.3f;
            float f4 = f3 / 3.0f;
            qz3Var.d = f4;
            qz3Var.e = f4;
            float f5 = f3 / 2.0f;
            qz3Var.a = Utilities.i(((qc7Var.getScaleX() * vc7Var.T.getTimeX()) + r9[0]) - f5, nm.q.x - f3, 0.0f);
            qz3Var.b = ((qc7Var.getScaleY() * vc7Var.T.getTimeY()) + r9[1]) - f5;
        }
    }
}
