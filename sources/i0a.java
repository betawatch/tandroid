// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i0a extends ad3 {
    @Override // ad3, ipa
    public final boolean r(rc9 rc9Var, n59 n59Var, int i, int i2, int i3, int i4) {
        m0a m0aVar;
        l0a l0aVar;
        View view = rc9Var.a;
        if ((view instanceof m0a) && (l0aVar = (m0aVar = (m0a) view).a) != null) {
            l0aVar.h = l0aVar.M;
            l0aVar.f = l0aVar.N;
            l0aVar.g = l0aVar.O;
            m0aVar.b.f(true, 0.0f);
            m0aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(rc9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(rc9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new zc3(rc9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // ipa
    public final boolean t(rc9 rc9Var) {
        return true;
    }
}
