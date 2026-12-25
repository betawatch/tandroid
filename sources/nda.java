// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nda extends rh3 {
    @Override // rh3, o4b
    public final boolean r(vo9 vo9Var, gh9 gh9Var, int i, int i2, int i3, int i4) {
        tda tdaVar;
        sda sdaVar;
        View view = vo9Var.a;
        if ((view instanceof tda) && (sdaVar = (tdaVar = (tda) view).a) != null) {
            sdaVar.h = sdaVar.M;
            sdaVar.f = sdaVar.N;
            sdaVar.g = sdaVar.O;
            tdaVar.b.f(true, 0.0f);
            tdaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(vo9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(vo9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new qh3(vo9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // o4b
    public final boolean t(vo9 vo9Var) {
        return true;
    }
}
