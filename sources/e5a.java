// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e5a extends ve3 {
    @Override // ve3, tva
    public final boolean r(eh9 eh9Var, o99 o99Var, int i, int i2, int i3, int i4) {
        k5a k5aVar;
        j5a j5aVar;
        View view = eh9Var.a;
        if ((view instanceof k5a) && (j5aVar = (k5aVar = (k5a) view).a) != null) {
            j5aVar.h = j5aVar.M;
            j5aVar.f = j5aVar.N;
            j5aVar.g = j5aVar.O;
            k5aVar.b.e(true, 0.0f);
            k5aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(eh9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(eh9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new ue3(eh9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // tva
    public final boolean t(eh9 eh9Var) {
        return true;
    }
}
