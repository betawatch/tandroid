// default package

import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sg1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ xa9 b;
    public final /* synthetic */ tg1 c;

    public sg1(tg1 tg1Var, View view, xa9 xa9Var) {
        this.c = tg1Var;
        this.a = view;
        this.b = xa9Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        a aVar2;
        a aVar3;
        View view = this.a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        wg1 wg1Var = this.c.n;
        int measuredHeight = wg1Var.w.getMeasuredHeight();
        int top = view.getTop();
        view.getBottom();
        int i = top >= 0 ? 0 : -top;
        int measuredHeight2 = view.getMeasuredHeight();
        if (measuredHeight2 > measuredHeight) {
            measuredHeight2 = i + measuredHeight;
        }
        View view2 = this.b.a;
        if (view2 instanceof bd2) {
            int heightWithKeyboard = (wg1Var.Y.getHeightWithKeyboard() - hm.L(48.0f)) - wg1Var.w.getTop();
            float y = view.getY();
            aVar3 = ((e) wg1Var).actionBar;
            ((bd2) view).D3(i, measuredHeight2 - i, heightWithKeyboard, 0.0f, (y + aVar3.getMeasuredHeight()) - wg1Var.Y.getBackgroundTranslationY(), wg1Var.Y.getMeasuredWidth(), wg1Var.Y.getBackgroundSizeY(), 0, 0, 0);
            return true;
        }
        if (!(view2 instanceof dm1)) {
            return true;
        }
        aVar = ((e) wg1Var).actionBar;
        if (aVar == null || wg1Var.Y == null) {
            return true;
        }
        dm1 dm1Var = (dm1) view;
        float y2 = view.getY();
        aVar2 = ((e) wg1Var).actionBar;
        dm1Var.k0((y2 + aVar2.getMeasuredHeight()) - wg1Var.Y.getBackgroundTranslationY(), wg1Var.Y.getBackgroundSizeY());
        return true;
    }
}
