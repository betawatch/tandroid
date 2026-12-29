// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fg5 extends oi5 {
    @Override // oi5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (nm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
