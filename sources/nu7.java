// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nu7 extends qqb {
    public ImageView a0;

    @Override // qqb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = pf6.a0 ? ol.M(17.0f) : (i3 - i) - ol.M(41.0f);
        int D = op8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, ol.M(24.0f) + M, ol.M(24.0f) + D);
    }

    @Override // qqb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
