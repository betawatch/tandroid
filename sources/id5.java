// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class id5 extends pf5 {
    @Override // pf5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
