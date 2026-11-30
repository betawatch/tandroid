// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p87 extends fw3 {
    public final int[] O;
    public final /* synthetic */ z87 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p87(z87 z87Var, o87 o87Var, int i) {
        super(i, o87Var);
        this.P = z87Var;
        this.O = new int[2];
    }

    @Override // fw3
    public final void g(ew3 ew3Var) {
        z87 z87Var = this.P;
        v87 v87Var = z87Var.K;
        if (ew3Var != null) {
            if (z87Var.l0 != null) {
                ew3Var.c = true;
                float f = (fw3.f() * hl.p) / 1.3f;
                float f2 = f / 3.0f;
                ew3Var.d = f2;
                ew3Var.e = f2;
                ew3Var.a = Utilities.i(z87Var.l0.right - (0.75f * f), hl.q.x - f, 0.0f);
                ew3Var.b = z87Var.l0.bottom - (f / 2.0f);
                return;
            }
            fc2 fc2Var = z87Var.Q;
            if (fc2Var == null || !fc2Var.isAttachedToWindow() || z87Var.Q.getMessageObject() == null || z87Var.Q.getMessageObject().e1() != z87Var.R) {
                return;
            }
            z87Var.Q.getLocationOnScreen(this.O);
            ew3Var.c = true;
            float f3 = (fw3.f() * hl.p) / 1.3f;
            float f4 = f3 / 3.0f;
            ew3Var.d = f4;
            ew3Var.e = f4;
            float f5 = f3 / 2.0f;
            ew3Var.a = Utilities.i(((v87Var.getScaleX() * z87Var.Q.getTimeX()) + r9[0]) - f5, hl.q.x - f3, 0.0f);
            ew3Var.b = ((v87Var.getScaleY() * z87Var.Q.getTimeY()) + r9[1]) - f5;
        }
    }
}
