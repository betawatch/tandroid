// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rl5 extends gm5 {
    @Override // gm5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (cn.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
