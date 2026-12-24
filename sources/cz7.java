// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cz7 extends gxb {
    public ImageView b0;

    @Override // gxb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = wi6.a0 ? bm.M(17.0f) : (i3 - i) - bm.M(41.0f);
        int E = vu8.E(24.0f, i4 - i2, 2);
        this.b0.layout(M, E, bm.M(24.0f) + M, bm.M(24.0f) + E);
    }

    @Override // gxb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b0.measure(i, i2);
    }
}
