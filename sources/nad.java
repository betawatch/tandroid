// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class nad extends mad {
    public nu5 o;
    public nu5 p;
    public nu5 q;

    public nad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // qad
    public nu5 h() {
        nu5 nu5Var = this.p;
        if (nu5Var != null) {
            return nu5Var;
        }
        nu5 c = nu5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // qad
    public nu5 j() {
        nu5 nu5Var = this.o;
        if (nu5Var != null) {
            return nu5Var;
        }
        nu5 c = nu5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // qad
    public nu5 l() {
        nu5 nu5Var = this.q;
        if (nu5Var != null) {
            return nu5Var;
        }
        nu5 c = nu5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // kad, qad
    public tad m(int i, int i2, int i3, int i4) {
        return tad.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // lad, qad
    public void s(nu5 nu5Var) {
    }
}
