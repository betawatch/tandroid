// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class of5 extends dg5 {
    @Override // dg5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
