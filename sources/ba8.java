// default package

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ba8 extends NestedScrollView {
    public View c0;
    public final /* synthetic */ ea8 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(ea8 ea8Var, Activity activity) {
        super(activity);
        this.d0 = ea8Var;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final int e(Rect rect) {
        if (this.c0 == null || this.d0.m1.getTop() != getPaddingTop()) {
            return 0;
        }
        int e = super.e(rect);
        int currentActionBarHeight = a.getCurrentActionBarHeight() - (((this.c0.getTop() - getScrollY()) + rect.top) + e);
        return currentActionBarHeight > 0 ? qm8.C(10.0f, currentActionBarHeight, e) : e;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.c0 = view2;
        super.requestChildFocus(view, view2);
    }
}
