// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k3a extends ee3 {
    @Override // ee3, rta
    public final boolean r(ef9 ef9Var, n79 n79Var, int i, int i2, int i3, int i4) {
        q3a q3aVar;
        p3a p3aVar;
        View view = ef9Var.a;
        if ((view instanceof q3a) && (p3aVar = (q3aVar = (q3a) view).a) != null) {
            p3aVar.h = p3aVar.M;
            p3aVar.f = p3aVar.N;
            p3aVar.g = p3aVar.O;
            q3aVar.b.e(true, 0.0f);
            q3aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ef9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(ef9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new de3(ef9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // rta
    public final boolean t(ef9 ef9Var) {
        return true;
    }
}
