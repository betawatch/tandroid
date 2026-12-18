// default package

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tm8 extends NestedScrollView {
    public View c0;
    public final /* synthetic */ an8 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm8(an8 an8Var, Activity activity) {
        super(activity);
        this.d0 = an8Var;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final int c(Rect rect) {
        if (this.c0 == null || this.d0.m1.getTop() != getPaddingTop()) {
            return 0;
        }
        int c = super.c(rect);
        int currentActionBarHeight = a.getCurrentActionBarHeight() - (((this.c0.getTop() - getScrollY()) + rect.top) + c);
        return currentActionBarHeight > 0 ? wz8.C(10.0f, currentActionBarHeight, c) : c;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.c0 = view2;
        super.requestChildFocus(view, view2);
    }
}
