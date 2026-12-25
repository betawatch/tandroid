// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b58 extends w3c {
    public ImageView e0;

    @Override // w3c, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = uo6.a0 ? cn.M(17.0f) : (i3 - i) - cn.M(41.0f);
        int E = k09.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, cn.M(24.0f) + M, cn.M(24.0f) + E);
    }

    @Override // w3c, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
