// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nea extends th3 {
    @Override // th3, n5b
    public final boolean r(vp9 vp9Var, gi9 gi9Var, int i, int i2, int i3, int i4) {
        tea teaVar;
        sea seaVar;
        View view = vp9Var.a;
        if ((view instanceof tea) && (seaVar = (teaVar = (tea) view).a) != null) {
            seaVar.h = seaVar.M;
            seaVar.f = seaVar.N;
            seaVar.g = seaVar.O;
            teaVar.b.f(true, 0.0f);
            teaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(vp9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(vp9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new sh3(vp9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // n5b
    public final boolean t(vp9 vp9Var) {
        return true;
    }
}
