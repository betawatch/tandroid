// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k58 extends hod {
    public ImageView e0;

    @Override // hod, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = qo6.a0 ? an.M(17.0f) : (i3 - i) - an.M(41.0f);
        int E = g19.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, an.M(24.0f) + M, an.M(24.0f) + E);
    }

    @Override // hod, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
