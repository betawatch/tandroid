// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cv7 extends rre {
    public ImageView e0;

    @Override // rre, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = rf6.a0 ? pm.M(17.0f) : (i3 - i) - pm.M(41.0f);
        int E = qp8.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, pm.M(24.0f) + M, pm.M(24.0f) + E);
    }

    @Override // rre, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
