// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ka7 extends xx3 {
    public final int[] O;
    public final /* synthetic */ ua7 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka7(ua7 ua7Var, ja7 ja7Var, int i) {
        super(i, ja7Var);
        this.P = ua7Var;
        this.O = new int[2];
    }

    @Override // xx3
    public final void g(wx3 wx3Var) {
        ua7 ua7Var = this.P;
        qa7 qa7Var = ua7Var.K;
        if (wx3Var != null) {
            if (ua7Var.l0 != null) {
                wx3Var.c = true;
                float f = (xx3.f() * pl.p) / 1.3f;
                float f2 = f / 3.0f;
                wx3Var.d = f2;
                wx3Var.e = f2;
                wx3Var.a = Utilities.i(ua7Var.l0.right - (0.75f * f), pl.q.x - f, 0.0f);
                wx3Var.b = ua7Var.l0.bottom - (f / 2.0f);
                return;
            }
            md2 md2Var = ua7Var.Q;
            if (md2Var == null || !md2Var.isAttachedToWindow() || ua7Var.Q.getMessageObject() == null || ua7Var.Q.getMessageObject().f1() != ua7Var.R) {
                return;
            }
            ua7Var.Q.getLocationOnScreen(this.O);
            wx3Var.c = true;
            float f3 = (xx3.f() * pl.p) / 1.3f;
            float f4 = f3 / 3.0f;
            wx3Var.d = f4;
            wx3Var.e = f4;
            float f5 = f3 / 2.0f;
            wx3Var.a = Utilities.i(((qa7Var.getScaleX() * ua7Var.Q.getTimeX()) + r9[0]) - f5, pl.q.x - f3, 0.0f);
            wx3Var.b = ((qa7Var.getScaleY() * ua7Var.Q.getTimeY()) + r9[1]) - f5;
        }
    }
}
