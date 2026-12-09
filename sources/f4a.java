// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f4a extends je3 {
    @Override // je3, oua
    public final boolean r(ig9 ig9Var, t89 t89Var, int i, int i2, int i3, int i4) {
        l4a l4aVar;
        k4a k4aVar;
        View view = ig9Var.a;
        if ((view instanceof l4a) && (k4aVar = (l4aVar = (l4a) view).a) != null) {
            k4aVar.h = k4aVar.M;
            k4aVar.f = k4aVar.N;
            k4aVar.g = k4aVar.O;
            l4aVar.b.e(true, 0.0f);
            l4aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ig9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(ig9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new ie3(ig9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // oua
    public final boolean t(ig9 ig9Var) {
        return true;
    }
}
