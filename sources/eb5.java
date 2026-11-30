// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eb5 extends tb5 {
    @Override // tb5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (hl.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
