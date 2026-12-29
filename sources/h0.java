// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h0 extends tie {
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
        int M = nm.M(3.0f);
        float M2 = (nm.M(60.0f) - ((measuredHeight + M) + measuredHeight2)) / 2.0f;
        childAt.setTranslationY(nm.V1((nm.M(50.0f) - measuredHeight) / 2.0f, M2, this.P) - childAt.getTop());
        valueTextView.setTranslationY((((1.0f - this.P) * nm.M(5.0f)) + ((M2 + measuredHeight) + M)) - valueTextView.getTop());
        valueTextView.setAlpha(this.P);
    }

    @Override // tie, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), Math.round(nm.Y1(this.P, nm.M(50.0f), nm.M(60.0f))));
    }
}
