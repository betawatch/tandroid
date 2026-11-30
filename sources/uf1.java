// default package

import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uf1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ na9 b;
    public final /* synthetic */ vf1 c;

    public uf1(vf1 vf1Var, View view, na9 na9Var) {
        this.c = vf1Var;
        this.a = view;
        this.b = na9Var;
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
        if (view2 instanceof ec2) {
            int heightWithKeyboard = (yf1Var.Y.getHeightWithKeyboard() - gl.M(48.0f)) - yf1Var.w.getTop();
            float y = view.getY();
            aVar3 = ((e) yf1Var).actionBar;
            ((ec2) view).D3(i, measuredHeight2 - i, heightWithKeyboard, 0.0f, (y + aVar3.getMeasuredHeight()) - yf1Var.Y.getBackgroundTranslationY(), yf1Var.Y.getMeasuredWidth(), yf1Var.Y.getBackgroundSizeY(), 0, 0, 0);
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
        fl1Var.j0((y2 + aVar2.getMeasuredHeight()) - yf1Var.Y.getBackgroundTranslationY(), yf1Var.Y.getBackgroundSizeY());
        return true;
    }
}
