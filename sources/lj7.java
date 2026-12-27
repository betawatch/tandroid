// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lj7 extends t24 {
    public final int[] R;
    public final /* synthetic */ vj7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj7(vj7 vj7Var, kj7 kj7Var, int i) {
        super(i, kj7Var);
        this.S = vj7Var;
        this.R = new int[2];
    }

    @Override // t24
    public final void g(s24 s24Var) {
        vj7 vj7Var = this.S;
        rj7 rj7Var = vj7Var.N;
        if (s24Var != null) {
            if (vj7Var.o0 != null) {
                s24Var.c = true;
                float f = (t24.f() * an.p) / 1.3f;
                float f2 = f / 3.0f;
                s24Var.d = f2;
                s24Var.e = f2;
                s24Var.a = Utilities.i(vj7Var.o0.right - (0.75f * f), an.q.x - f, 0.0f);
                s24Var.b = vj7Var.o0.bottom - (f / 2.0f);
                return;
            }
            wf2 wf2Var = vj7Var.T;
            if (wf2Var == null || !wf2Var.isAttachedToWindow() || vj7Var.T.getMessageObject() == null || vj7Var.T.getMessageObject().i1() != vj7Var.U) {
                return;
            }
            vj7Var.T.getLocationOnScreen(this.R);
            s24Var.c = true;
            float f3 = (t24.f() * an.p) / 1.3f;
            float f4 = f3 / 3.0f;
            s24Var.d = f4;
            s24Var.e = f4;
            float f5 = f3 / 2.0f;
            s24Var.a = Utilities.i(((rj7Var.getScaleX() * vj7Var.T.getTimeX()) + r9[0]) - f5, an.q.x - f3, 0.0f);
            s24Var.b = ((rj7Var.getScaleY() * vj7Var.T.getTimeY()) + r9[1]) - f5;
        }
    }
}
