// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class iwc extends ul3 {
    public final ShapeDrawable H;
    public final /* synthetic */ xwc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwc(xwc xwcVar, Context context) {
        super(context);
        this.I = xwcVar;
        this.H = wtb.b0(ol.M(22.0f), xwcVar.getThemedColor(wtb.d6));
    }

    @Override // ul3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(wtb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
