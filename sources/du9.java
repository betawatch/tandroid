// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class du9 extends c8 {
    public final int e0;
    public long f0;
    public bu9 g0;

    public du9(int i, krd krdVar, Context context) {
        super(0, krdVar, context, false, false);
        this.e0 = i;
        setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c(ord.y8, ord.z8);
        setIconColor(-1);
        this.c.setTranslationX(an.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ke(this, (byte) 15));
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
