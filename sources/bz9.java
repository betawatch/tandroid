// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bz9 extends hd3 {
    @Override // hd3, woa
    public final boolean r(xa9 xa9Var, b39 b39Var, int i, int i2, int i3, int i4) {
        hz9 hz9Var;
        gz9 gz9Var;
        View view = xa9Var.a;
        if ((view instanceof hz9) && (gz9Var = (hz9Var = (hz9) view).a) != null) {
            gz9Var.h = gz9Var.M;
            gz9Var.f = gz9Var.N;
            gz9Var.g = gz9Var.O;
            hz9Var.b.e(true, 0.0f);
            hz9Var.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(xa9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(xa9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new gd3(xa9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // woa
    public final boolean t(xa9 xa9Var) {
        return true;
    }
}
