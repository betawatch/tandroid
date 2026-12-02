// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
