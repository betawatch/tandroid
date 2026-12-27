// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gu9 extends c8 {
    public final int e0;
    public long f0;
    public eu9 g0;

    public gu9(int i, krd krdVar, Context context) {
        super(0, krdVar, context, false, false);
        this.e0 = i;
        setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        int i2 = ord.y8;
        int i3 = ord.z8;
        c(i2, i3);
        h(ord.u0(i3, krdVar), PorterDuff.Mode.SRC_IN);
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
