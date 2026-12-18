// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a48 extends b3c {
    public ImageView e0;

    @Override // b3c, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = on6.a0 ? cm.M(17.0f) : (i3 - i) - cm.M(41.0f);
        int E = wz8.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, cm.M(24.0f) + M, cm.M(24.0f) + E);
    }

    @Override // b3c, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
