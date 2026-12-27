// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gl5 extends xn5 {
    @Override // xn5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (an.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
