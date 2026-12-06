// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class md5 extends be5 {
    @Override // be5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (ul.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
