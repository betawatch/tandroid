// default package

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s05 extends ve3 {
    public final ColorDrawable F;
    public final /* synthetic */ b15 G;

    public s05(b15 b15Var) {
        this.G = b15Var;
        this.F = new ColorDrawable(b15Var.z1);
    }

    @Override // ve3, qg9
    public final void m() {
        this.G.m1 = false;
        super.m();
    }

    @Override // ve3, wva
    public final boolean r(hh9 hh9Var, r99 r99Var, int i, int i2, int i3, int i4) {
        if (this.G.m1) {
            v(hh9Var);
            return false;
        }
        View view = hh9Var.a;
        if (view instanceof y05) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / bm.M(44.0f));
        }
        return super.r(hh9Var, r99Var, i, i2, i3, i4);
    }

    @Override // wva
    public final void x(hh9 hh9Var) {
        hh9Var.a.setTranslationZ(0.0f);
        hh9Var.a.setBackground(null);
    }
}
