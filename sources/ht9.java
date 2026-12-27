// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ht9 extends c8 {
    public final int e0;
    public long f0;
    public ft9 g0;

    public ht9(int i, bqd bqdVar, Context context) {
        super(0, bqdVar, context, false, false);
        this.e0 = i;
        setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        int i2 = fqd.y8;
        int i3 = fqd.z8;
        c(i2, i3);
        h(fqd.u0(i3, bqdVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(an.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ke(this, (byte) 16));
    }

    @Override // c8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = an.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
