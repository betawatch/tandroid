// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mu7 extends pqb {
    public ImageView a0;

    @Override // pqb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = of6.a0 ? ol.M(17.0f) : (i3 - i) - ol.M(41.0f);
        int D = np8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, ol.M(24.0f) + M, ol.M(24.0f) + D);
    }

    @Override // pqb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
