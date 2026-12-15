// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h5a extends ve3 {
    @Override // ve3, wva
    public final boolean r(hh9 hh9Var, r99 r99Var, int i, int i2, int i3, int i4) {
        n5a n5aVar;
        m5a m5aVar;
        View view = hh9Var.a;
        if ((view instanceof n5a) && (m5aVar = (n5aVar = (n5a) view).a) != null) {
            m5aVar.h = m5aVar.M;
            m5aVar.f = m5aVar.N;
            m5aVar.g = m5aVar.O;
            n5aVar.b.e(true, 0.0f);
            n5aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(hh9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(hh9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new ue3(hh9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // wva
    public final boolean t(hh9 hh9Var) {
        return true;
    }
}
