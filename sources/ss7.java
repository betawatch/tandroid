// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ss7 extends pob {
    public ImageView a0;

    @Override // pob, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = xd6.a0 ? hl.M(17.0f) : (i3 - i) - hl.M(41.0f);
        int D = tn8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, hl.M(24.0f) + M, hl.M(24.0f) + D);
    }

    @Override // pob, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
