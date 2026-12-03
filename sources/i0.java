// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        int M = pl.M(3.0f);
        float M2 = (pl.M(60.0f) - ((measuredHeight + M) + measuredHeight2)) / 2.0f;
        childAt.setTranslationY(pl.T1((pl.M(50.0f) - measuredHeight) / 2.0f, M2, this.M) - childAt.getTop());
        valueTextView.setTranslationY((((1.0f - this.M) * pl.M(5.0f)) + ((M2 + measuredHeight) + M)) - valueTextView.getTop());
        valueTextView.setAlpha(this.M);
    }

    @Override // uqb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), Math.round(pl.W1(this.M, pl.M(50.0f), pl.M(60.0f))));
    }
}
