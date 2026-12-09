// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jx7 extends gtb {
    public ImageView a0;

    @Override // gtb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = kh6.a0 ? bm.M(17.0f) : (i3 - i) - bm.M(41.0f);
        int E = js8.E(24.0f, i4 - i2, 2);
        this.a0.layout(M, E, bm.M(24.0f) + M, bm.M(24.0f) + E);
    }

    @Override // gtb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
