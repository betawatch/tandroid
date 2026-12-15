// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b5a extends ve3 {
    @Override // ve3, qva
    public final boolean r(bh9 bh9Var, l99 l99Var, int i, int i2, int i3, int i4) {
        h5a h5aVar;
        g5a g5aVar;
        View view = bh9Var.a;
        if ((view instanceof h5a) && (g5aVar = (h5aVar = (h5a) view).a) != null) {
            g5aVar.h = g5aVar.M;
            g5aVar.f = g5aVar.N;
            g5aVar.g = g5aVar.O;
            h5aVar.b.e(true, 0.0f);
            h5aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(bh9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(bh9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new ue3(bh9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // qva
    public final boolean t(bh9 bh9Var) {
        return true;
    }
}
