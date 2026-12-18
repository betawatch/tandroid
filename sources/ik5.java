// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ik5 extends zm5 {
    @Override // zm5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (cm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
