// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class nvc extends bl3 {
    public final ShapeDrawable H;
    public final /* synthetic */ cwc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nvc(cwc cwcVar, Context context) {
        super(context);
        this.I = cwcVar;
        this.H = ctb.b0(gl.M(22.0f), cwcVar.getThemedColor(ctb.d6));
    }

    @Override // bl3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(ctb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
