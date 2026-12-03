// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nu7 extends qqb {
    public ImageView a0;

    @Override // qqb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = qf6.a0 ? pl.M(17.0f) : (i3 - i) - pl.M(41.0f);
        int D = op8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, pl.M(24.0f) + M, pl.M(24.0f) + D);
    }

    @Override // qqb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
