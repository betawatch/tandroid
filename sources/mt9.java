// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mt9 extends c8 {
    public final int e0;
    public long f0;
    public kt9 g0;

    public mt9(int i, z6c z6cVar, Context context) {
        super(0, z6cVar, context, false, false);
        this.e0 = i;
        setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        int i2 = d7c.y8;
        int i3 = d7c.z8;
        c(i2, i3);
        h(d7c.u0(i3, z6cVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(cn.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ke(this, (byte) 16));
    }

    @Override // c8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = cn.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
