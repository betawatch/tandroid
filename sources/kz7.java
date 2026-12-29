// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kz7 extends pie {
    public ImageView e0;

    @Override // pie, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = fj6.a0 ? nm.M(17.0f) : (i3 - i) - nm.M(41.0f);
        int E = nu8.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, nm.M(24.0f) + M, nm.M(24.0f) + E);
    }

    @Override // pie, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
