// default package

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kx4 extends wb3 {
    public final ColorDrawable F;

    public kx4(sx4 sx4Var) {
        this.F = new ColorDrawable(sx4Var.z1);
    }

    @Override // wb3, lka
    public final boolean r(z89 z89Var, a29 a29Var, int i, int i2, int i3, int i4) {
        View view = z89Var.a;
        if (view instanceof qx4) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / pm.M(44.0f));
        }
        return super.r(z89Var, a29Var, i, i2, i3, i4);
    }

    @Override // lka
    public final void x(z89 z89Var) {
        z89Var.a.setTranslationZ(0.0f);
        z89Var.a.setBackground(null);
    }
}
