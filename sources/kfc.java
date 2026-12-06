// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kfc extends ScrollView {
    public final int[] a;
    public final Rect b;
    public boolean c;
    public final /* synthetic */ lfc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kfc(lfc lfcVar, Context context) {
        super(context);
        this.d = lfcVar;
        this.a = new int[2];
        this.b = new Rect();
        this.c = true;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.c = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        super.onScrollChanged(i, i2, i3, i4);
        lfc lfcVar = this.d;
        TextView textView = lfcVar.c;
        if (textView != null) {
            int[] iArr = this.a;
            textView.getLocationOnScreen(iArr);
            int measuredHeight = lfcVar.c.getMeasuredHeight() + iArr[1];
            aVar = ((e) lfcVar).actionBar;
            boolean z = measuredHeight < aVar.getBottom();
            if (z != (lfcVar.c.getTag() == null)) {
                lfcVar.c.setTag(z ? null : 1);
                AnimatorSet animatorSet = lfcVar.L;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    lfcVar.L = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                lfcVar.L = animatorSet2;
                e91 e91Var = lfcVar.E;
                float[] fArr = {z ? 1.0f : 0.0f};
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property, fArr);
                aVar2 = ((e) lfcVar).actionBar;
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(aVar2.getTitleTextView(), (Property<tta, Float>) property, z ? 1.0f : 0.0f));
                lfcVar.L.setDuration(150L);
                lfcVar.L.addListener(new tcb(this, (byte) 16));
                lfcVar.L.start();
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (Build.VERSION.SDK_INT < 29 && view2 != null && !this.c) {
            scrollToDescendant(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.c = true;
        super.requestLayout();
    }

    @Override // android.widget.ScrollView
    public final void scrollToDescendant(View view) {
        Rect rect = this.b;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        rect.bottom = ul.M(120.0f) + rect.bottom;
        int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (computeScrollDeltaToGetChildRectOnScreen < 0) {
            computeScrollDeltaToGetChildRectOnScreen -= (getMeasuredHeight() - view.getMeasuredHeight()) / 2;
        }
        if (computeScrollDeltaToGetChildRectOnScreen != 0) {
            smoothScrollBy(0, computeScrollDeltaToGetChildRectOnScreen);
        }
    }
}
