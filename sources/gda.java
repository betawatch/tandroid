// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gda extends kh3 {
    @Override // kh3, h4b
    public final boolean r(qo9 qo9Var, bh9 bh9Var, int i, int i2, int i3, int i4) {
        mda mdaVar;
        lda ldaVar;
        View view = qo9Var.a;
        if ((view instanceof mda) && (ldaVar = (mdaVar = (mda) view).a) != null) {
            ldaVar.h = ldaVar.M;
            ldaVar.f = ldaVar.N;
            ldaVar.g = ldaVar.O;
            mdaVar.b.f(true, 0.0f);
            mdaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(qo9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(qo9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new jh3(qo9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // h4b
    public final boolean t(qo9 qo9Var) {
        return true;
    }
}
