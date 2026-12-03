// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lg6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public lg6(tg6 tg6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        oc0 oc0Var = new oc0((rtb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        oc0Var.q(tg6Var.getUserConfig().f());
        imageReceiver.U(tg6Var.getUserConfig().f(), oc0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = ol.M(62.0f);
        int M2 = ol.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = ol.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(ol.M(6.0f), ol.M(6.0f), ol.M(50.0f), ol.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(85.0f), TLObject.FLAG_30));
    }
}
