// default package

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t55 extends kh3 {
    public final ColorDrawable F;

    public t55(c65 c65Var) {
        this.F = new ColorDrawable(c65Var.z1);
    }

    @Override // kh3, h4b
    public final boolean r(qo9 qo9Var, bh9 bh9Var, int i, int i2, int i3, int i4) {
        View view = qo9Var.a;
        if (view instanceof z55) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / an.M(44.0f));
        }
        return super.r(qo9Var, bh9Var, i, i2, i3, i4);
    }

    @Override // h4b
    public final void x(qo9 qo9Var) {
        qo9Var.a.setTranslationZ(0.0f);
        qo9Var.a.setBackground(null);
    }
}
