// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tg9 extends a8 {
    public final int W;
    public long a0;
    public rg9 b0;

    public tg9(int i, trb trbVar, Context context) {
        super(0, trbVar, context, false, false);
        this.W = i;
        setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        int i2 = xrb.E8;
        int i3 = xrb.F8;
        c(i2, i3);
        g(xrb.v0(i3, trbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(hl.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new xc(this, (byte) 16));
    }

    @Override // a8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
