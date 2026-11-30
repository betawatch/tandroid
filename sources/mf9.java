// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mf9 extends a8 {
    public final int W;
    public long a0;
    public kf9 b0;

    public mf9(int i, kqb kqbVar, Context context) {
        super(0, kqbVar, context, false, false);
        this.W = i;
        setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        int i2 = pqb.E8;
        int i3 = pqb.F8;
        c(i2, i3);
        g(pqb.v0(i3, kqbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(gl.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new wc(this, (byte) 16));
    }

    @Override // a8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = gl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
