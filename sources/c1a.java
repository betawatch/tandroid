// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c1a extends fd3 {
    @Override // fd3, bra
    public final boolean r(yc9 yc9Var, c59 c59Var, int i, int i2, int i3, int i4) {
        i1a i1aVar;
        h1a h1aVar;
        View view = yc9Var.a;
        if ((view instanceof i1a) && (h1aVar = (i1aVar = (i1a) view).a) != null) {
            h1aVar.h = h1aVar.M;
            h1aVar.f = h1aVar.N;
            h1aVar.g = h1aVar.O;
            i1aVar.b.e(true, 0.0f);
            i1aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(yc9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(yc9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new ed3(yc9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // bra
    public final boolean t(yc9 yc9Var) {
        return true;
    }
}
