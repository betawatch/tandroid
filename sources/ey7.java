// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ey7 extends tfe {
    public ImageView e0;

    @Override // tfe, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ki6.a0 ? nm.M(17.0f) : (i3 - i) - nm.M(41.0f);
        int E = vs8.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, nm.M(24.0f) + M, nm.M(24.0f) + E);
    }

    @Override // tfe, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
