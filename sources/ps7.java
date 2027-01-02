// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ps7 extends wre {
    public ImageView e0;

    @Override // wre, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = md6.a0 ? pm.M(17.0f) : (i3 - i) - pm.M(41.0f);
        int E = qm8.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, pm.M(24.0f) + M, pm.M(24.0f) + E);
    }

    @Override // wre, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
