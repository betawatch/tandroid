// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gd5 extends vd5 {
    @Override // vd5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pl.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
