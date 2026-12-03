// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i0 extends uqb {
    public boolean L;
    public float M;
    public float N;
    public ValueAnimator O;

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View childAt = getChildAt(0);
        TextView valueTextView = getValueTextView();
        if (childAt == null || valueTextView == null) {
            return;
        }
        int measuredHeight = childAt.getMeasuredHeight();
        int measuredHeight2 = valueTextView.getMeasuredHeight();
        int M = ol.M(3.0f);
        float M2 = (ol.M(60.0f) - ((measuredHeight + M) + measuredHeight2)) / 2.0f;
        childAt.setTranslationY(ol.S1((ol.M(50.0f) - measuredHeight) / 2.0f, M2, this.M) - childAt.getTop());
        valueTextView.setTranslationY((((1.0f - this.M) * ol.M(5.0f)) + ((M2 + measuredHeight) + M)) - valueTextView.getTop());
        valueTextView.setAlpha(this.M);
    }

    @Override // uqb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), Math.round(ol.V1(this.M, ol.M(50.0f), ol.M(60.0f))));
    }
}
