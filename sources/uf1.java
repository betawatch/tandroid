// default package

import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uf1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ub9 b;
    public final /* synthetic */ vf1 c;

    public uf1(vf1 vf1Var, View view, ub9 ub9Var) {
        this.c = vf1Var;
        this.a = view;
        this.b = ub9Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        a aVar2;
        a aVar3;
        View view = this.a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        yf1 yf1Var = this.c.n;
        int measuredHeight = yf1Var.w.getMeasuredHeight();
        int top = view.getTop();
        view.getBottom();
        int i = top >= 0 ? 0 : -top;
        int measuredHeight2 = view.getMeasuredHeight();
        if (measuredHeight2 > measuredHeight) {
            measuredHeight2 = i + measuredHeight;
        }
        View view2 = this.b.a;
        if (view2 instanceof fc2) {
            int heightWithKeyboard = (yf1Var.Y.getHeightWithKeyboard() - hl.M(48.0f)) - yf1Var.w.getTop();
            float y = view.getY();
            aVar3 = ((e) yf1Var).actionBar;
            ((fc2) view).D3(i, measuredHeight2 - i, heightWithKeyboard, 0.0f, (y + aVar3.getMeasuredHeight()) - yf1Var.Y.getBackgroundTranslationY(), yf1Var.Y.getMeasuredWidth(), yf1Var.Y.getBackgroundSizeY(), 0, 0, 0);
            return true;
        }
        if (!(view2 instanceof fl1)) {
            return true;
        }
        aVar = ((e) yf1Var).actionBar;
        if (aVar == null || yf1Var.Y == null) {
            return true;
        }
        fl1 fl1Var = (fl1) view;
        float y2 = view.getY();
        aVar2 = ((e) yf1Var).actionBar;
        fl1Var.k0((y2 + aVar2.getMeasuredHeight()) - yf1Var.Y.getBackgroundTranslationY(), yf1Var.Y.getBackgroundSizeY());
        return true;
    }
}
