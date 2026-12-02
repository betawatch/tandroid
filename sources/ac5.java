// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ac5 extends te5 {
    @Override // te5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (gl.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
