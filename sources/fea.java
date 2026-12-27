// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fea extends lh3 {
    @Override // lh3, g5b
    public final boolean r(pp9 pp9Var, ai9 ai9Var, int i, int i2, int i3, int i4) {
        lea leaVar;
        kea keaVar;
        View view = pp9Var.a;
        if ((view instanceof lea) && (keaVar = (leaVar = (lea) view).a) != null) {
            keaVar.h = keaVar.M;
            keaVar.f = keaVar.N;
            keaVar.g = keaVar.O;
            leaVar.b.f(true, 0.0f);
            leaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(pp9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(pp9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new kh3(pp9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // g5b
    public final boolean t(pp9 pp9Var) {
        return true;
    }
}
