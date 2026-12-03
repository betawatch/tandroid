// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mi9 extends a8 {
    public final int W;
    public long a0;
    public ki9 b0;

    public mi9(int i, rtb rtbVar, Context context) {
        super(0, rtbVar, context, false, false);
        this.W = i;
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        int i2 = wtb.E8;
        int i3 = wtb.F8;
        c(i2, i3);
        g(wtb.v0(i3, rtbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(ol.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ed(this, (byte) 17));
    }

    @Override // a8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = ol.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
