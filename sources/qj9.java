// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qj9 extends b8 {
    public final int W;
    public long a0;
    public oj9 b0;

    public qj9(int i, hvb hvbVar, Context context) {
        super(0, hvbVar, context, false, false);
        this.W = i;
        setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        c(lvb.E8, lvb.F8);
        setIconColor(-1);
        this.c.setTranslationX(pl.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new fd(this, (byte) 16));
    }

    @Override // b8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
