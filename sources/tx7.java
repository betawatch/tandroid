// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tx7 extends pub {
    public ImageView b0;

    @Override // pub, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = fi6.a0 ? bm.M(17.0f) : (i3 - i) - bm.M(41.0f);
        int E = zs8.E(24.0f, i4 - i2, 2);
        this.b0.layout(M, E, bm.M(24.0f) + M, bm.M(24.0f) + E);
    }

    @Override // pub, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b0.measure(i, i2);
    }
}
