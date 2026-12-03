// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s1a extends yd3 {
    @Override // yd3, rra
    public final boolean r(od9 od9Var, v59 v59Var, int i, int i2, int i3, int i4) {
        y1a y1aVar;
        x1a x1aVar;
        View view = od9Var.a;
        if ((view instanceof y1a) && (x1aVar = (y1aVar = (y1a) view).a) != null) {
            x1aVar.h = x1aVar.M;
            x1aVar.f = x1aVar.N;
            x1aVar.g = x1aVar.O;
            y1aVar.b.e(true, 0.0f);
            y1aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(od9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(od9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new xd3(od9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // rra
    public final boolean t(od9 od9Var) {
        return true;
    }
}
