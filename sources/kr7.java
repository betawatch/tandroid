// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kr7 extends hnb {
    public ImageView a0;

    @Override // hnb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = sc6.a0 ? gl.M(17.0f) : (i3 - i) - gl.M(41.0f);
        int D = km8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, gl.M(24.0f) + M, gl.M(24.0f) + D);
    }

    @Override // hnb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
