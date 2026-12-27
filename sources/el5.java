// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class el5 extends vn5 {
    @Override // vn5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (an.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
