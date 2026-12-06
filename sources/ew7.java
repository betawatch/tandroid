// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ew7 extends ksb {
    public ImageView a0;

    @Override // ksb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = fg6.a0 ? ul.M(17.0f) : (i3 - i) - ul.M(41.0f);
        int E = er8.E(24.0f, i4 - i2, 2);
        this.a0.layout(M, E, ul.M(24.0f) + M, ul.M(24.0f) + E);
    }

    @Override // ksb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
