// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
