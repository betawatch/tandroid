// default package

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ub8 extends NestedScrollView {
    public View W;
    public final /* synthetic */ bc8 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub8(bc8 bc8Var, Activity activity) {
        super(activity);
        this.a0 = bc8Var;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final int c(Rect rect) {
        if (this.W == null || this.a0.j1.getTop() != getPaddingTop()) {
            return 0;
        }
        int c = super.c(rect);
        int currentActionBarHeight = a.getCurrentActionBarHeight() - (((this.W.getTop() - getScrollY()) + rect.top) + c);
        return currentActionBarHeight > 0 ? zo8.B(10.0f, currentActionBarHeight, c) : c;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.W = view2;
        super.requestChildFocus(view, view2);
    }
}
