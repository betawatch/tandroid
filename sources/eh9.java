// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eh9 extends c8 {
    public final int e0;
    public long f0;
    public ch9 g0;

    public eh9(int i, wue wueVar, Context context) {
        super(0, wueVar, context, false, false);
        this.e0 = i;
        setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c(ave.y8, ave.z8);
        setIconColor(-1);
        this.c.setTranslationX(pm.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ie(this, (byte) 15));
    }

    @Override // c8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
