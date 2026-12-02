// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class t1a extends yd3 {
    @Override // yd3, sra
    public final boolean r(pd9 pd9Var, w59 w59Var, int i, int i2, int i3, int i4) {
        z1a z1aVar;
        y1a y1aVar;
        View view = pd9Var.a;
        if ((view instanceof z1a) && (y1aVar = (z1aVar = (z1a) view).a) != null) {
            y1aVar.h = y1aVar.M;
            y1aVar.f = y1aVar.N;
            y1aVar.g = y1aVar.O;
            z1aVar.b.e(true, 0.0f);
            z1aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(pd9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(pd9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new xd3(pd9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // sra
    public final boolean t(pd9 pd9Var) {
        return true;
    }
}
