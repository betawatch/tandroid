// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class md9 extends c8 {
    public final int e0;
    public long f0;
    public sv8 g0;

    public md9(int i, ave aveVar, Context context) {
        super(0, aveVar, context, false, false);
        this.e0 = i;
        setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        int i2 = eve.y8;
        int i3 = eve.z8;
        c(i2, i3);
        h(eve.u0(i3, aveVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(pm.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ie(this, (byte) 17));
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
