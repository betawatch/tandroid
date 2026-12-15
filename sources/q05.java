// default package

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class q05 extends ve3 {
    public final ColorDrawable F;
    public final /* synthetic */ z05 G;

    public q05(z05 z05Var) {
        this.G = z05Var;
        this.F = new ColorDrawable(z05Var.z1);
    }

    @Override // ve3, og9
    public final void m() {
        this.G.m1 = false;
        super.m();
    }

    @Override // ve3, uva
    public final boolean r(fh9 fh9Var, p99 p99Var, int i, int i2, int i3, int i4) {
        if (this.G.m1) {
            v(fh9Var);
            return false;
        }
        View view = fh9Var.a;
        if (view instanceof w05) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / bm.M(44.0f));
        }
        return super.r(fh9Var, p99Var, i, i2, i3, i4);
    }

    @Override // uva
    public final void x(fh9 fh9Var) {
        fh9Var.a.setTranslationZ(0.0f);
        fh9Var.a.setBackground(null);
    }
}
