// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h0 extends lod {
    public boolean O;
    public float P;
    public float Q;
    public ValueAnimator R;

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
        int M = an.M(3.0f);
        float M2 = (an.M(60.0f) - ((measuredHeight + M) + measuredHeight2)) / 2.0f;
        childAt.setTranslationY(an.V1((an.M(50.0f) - measuredHeight) / 2.0f, M2, this.P) - childAt.getTop());
        valueTextView.setTranslationY((((1.0f - this.P) * an.M(5.0f)) + ((M2 + measuredHeight) + M)) - valueTextView.getTop());
        valueTextView.setAlpha(this.P);
    }

    @Override // lod, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), Math.round(an.Y1(this.P, an.M(50.0f), an.M(60.0f))));
    }
}
