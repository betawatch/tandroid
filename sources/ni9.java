// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ni9 extends a8 {
    public final int W;
    public long a0;
    public li9 b0;

    public ni9(int i, stb stbVar, Context context) {
        super(0, stbVar, context, false, false);
        this.W = i;
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        int i2 = xtb.E8;
        int i3 = xtb.F8;
        c(i2, i3);
        g(xtb.v0(i3, stbVar), PorterDuff.Mode.SRC_IN);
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
