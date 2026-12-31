// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m97 extends by3 {
    public final int[] R;
    public final /* synthetic */ w97 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m97(w97 w97Var, l97 l97Var, int i) {
        super(i, l97Var);
        this.S = w97Var;
        this.R = new int[2];
    }

    @Override // by3
    public final void g(ay3 ay3Var) {
        w97 w97Var = this.S;
        s97 s97Var = w97Var.N;
        if (ay3Var != null) {
            if (w97Var.o0 != null) {
                ay3Var.c = true;
                float f = (by3.f() * pm.p) / 1.3f;
                float f2 = f / 3.0f;
                ay3Var.d = f2;
                ay3Var.e = f2;
                ay3Var.a = Utilities.i(w97Var.o0.right - (0.75f * f), pm.q.x - f, 0.0f);
                ay3Var.b = w97Var.o0.bottom - (f / 2.0f);
                return;
            }
            hc2 hc2Var = w97Var.T;
            if (hc2Var == null || !hc2Var.isAttachedToWindow() || w97Var.T.getMessageObject() == null || w97Var.T.getMessageObject().j1() != w97Var.U) {
                return;
            }
            w97Var.T.getLocationOnScreen(this.R);
            ay3Var.c = true;
            float f3 = (by3.f() * pm.p) / 1.3f;
            float f4 = f3 / 3.0f;
            ay3Var.d = f4;
            ay3Var.e = f4;
            float f5 = f3 / 2.0f;
            ay3Var.a = Utilities.i(((s97Var.getScaleX() * w97Var.T.getTimeX()) + r9[0]) - f5, pm.q.x - f3, 0.0f);
            ay3Var.b = ((s97Var.getScaleY() * w97Var.T.getTimeY()) + r9[1]) - f5;
        }
    }
}
