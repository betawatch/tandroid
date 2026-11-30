// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sy9 extends ic3 {
    @Override // ic3, ooa
    public final boolean r(na9 na9Var, u29 u29Var, int i, int i2, int i3, int i4) {
        yy9 yy9Var;
        xy9 xy9Var;
        View view = na9Var.a;
        if ((view instanceof yy9) && (xy9Var = (yy9Var = (yy9) view).a) != null) {
            xy9Var.h = xy9Var.M;
            xy9Var.f = xy9Var.N;
            xy9Var.g = xy9Var.O;
            yy9Var.b.e(true, 0.0f);
            yy9Var.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(na9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(na9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new hc3(na9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // ooa
    public final boolean t(na9 na9Var) {
        return true;
    }
}
