// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ovc extends bl3 {
    public final ShapeDrawable H;
    public final /* synthetic */ dwc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovc(dwc dwcVar, Context context) {
        super(context);
        this.I = dwcVar;
        this.H = etb.b0(gl.M(22.0f), dwcVar.getThemedColor(etb.d6));
    }

    @Override // bl3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(etb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
