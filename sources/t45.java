// default package

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t45 extends pg3 {
    public final ColorDrawable F;
    public final /* synthetic */ c55 G;

    public t45(c55 c55Var) {
        this.G = c55Var;
        this.F = new ColorDrawable(c55Var.C1);
    }

    @Override // pg3, ln9
    public final void m() {
        this.G.p1 = false;
        super.m();
    }

    @Override // pg3, r3b
    public final boolean r(co9 co9Var, mg9 mg9Var, int i, int i2, int i3, int i4) {
        if (this.G.p1) {
            v(co9Var);
            return false;
        }
        View view = co9Var.a;
        if (view instanceof z45) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / cm.M(44.0f));
        }
        return super.r(co9Var, mg9Var, i, i2, i3, i4);
    }

    @Override // r3b
    public final void x(co9 co9Var) {
        co9Var.a.setTranslationZ(0.0f);
        co9Var.a.setBackground(null);
    }
}
