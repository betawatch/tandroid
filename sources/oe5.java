// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oe5 extends gh5 {
    @Override // gh5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
