// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ek9 extends c8 {
    public final int b0;
    public long c0;
    public ck9 d0;

    public ek9(int i, nvb nvbVar, Context context) {
        super(0, nvbVar, context, false, false);
        this.b0 = i;
        setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        int i2 = svb.E8;
        int i3 = svb.F8;
        c(i2, i3);
        h(svb.w0(i3, nvbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(ul.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new jd(this, (byte) 17));
    }

    @Override // c8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = ul.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
