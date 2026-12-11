// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qe5 extends ff5 {
    @Override // ff5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (am.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(am.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
