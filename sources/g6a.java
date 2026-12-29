// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g6a extends re3 {
    @Override // re3, zva
    public final boolean r(ci9 ci9Var, ua9 ua9Var, int i, int i2, int i3, int i4) {
        l6a l6aVar;
        k6a k6aVar;
        View view = ci9Var.a;
        if ((view instanceof l6a) && (k6aVar = (l6aVar = (l6a) view).a) != null) {
            k6aVar.h = k6aVar.M;
            k6aVar.f = k6aVar.N;
            k6aVar.g = k6aVar.O;
            l6aVar.b.f(true, 0.0f);
            l6aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ci9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(ci9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new qe3(ci9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // zva
    public final boolean t(ci9 ci9Var) {
        return true;
    }
}
