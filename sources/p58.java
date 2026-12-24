// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p58 extends c5c {
    public ImageView e0;

    @Override // c5c, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = xo6.a0 ? cn.M(17.0f) : (i3 - i) - cn.M(41.0f);
        int E = j19.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, cn.M(24.0f) + M, cn.M(24.0f) + E);
    }

    @Override // c5c, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
