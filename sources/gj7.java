// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gj7 extends w24 {
    public final int[] R;
    public final /* synthetic */ qj7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj7(qj7 qj7Var, fj7 fj7Var, int i) {
        super(i, fj7Var);
        this.S = qj7Var;
        this.R = new int[2];
    }

    @Override // w24
    public final void g(v24 v24Var) {
        qj7 qj7Var = this.S;
        mj7 mj7Var = qj7Var.N;
        if (v24Var != null) {
            if (qj7Var.o0 != null) {
                v24Var.c = true;
                float f = (w24.f() * cn.p) / 1.3f;
                float f2 = f / 3.0f;
                v24Var.d = f2;
                v24Var.e = f2;
                v24Var.a = Utilities.i(qj7Var.o0.right - (0.75f * f), cn.q.x - f, 0.0f);
                v24Var.b = qj7Var.o0.bottom - (f / 2.0f);
                return;
            }
            dg2 dg2Var = qj7Var.T;
            if (dg2Var == null || !dg2Var.isAttachedToWindow() || qj7Var.T.getMessageObject() == null || qj7Var.T.getMessageObject().i1() != qj7Var.U) {
                return;
            }
            qj7Var.T.getLocationOnScreen(this.R);
            v24Var.c = true;
            float f3 = (w24.f() * cn.p) / 1.3f;
            float f4 = f3 / 3.0f;
            v24Var.d = f4;
            v24Var.e = f4;
            float f5 = f3 / 2.0f;
            v24Var.a = Utilities.i(((mj7Var.getScaleX() * qj7Var.T.getTimeX()) + r9[0]) - f5, cn.q.x - f3, 0.0f);
            v24Var.b = ((mj7Var.getScaleY() * qj7Var.T.getTimeY()) + r9[1]) - f5;
        }
    }
}
