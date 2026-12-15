// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t0d extends rm3 {
    public final ShapeDrawable H;
    public final /* synthetic */ i1d I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0d(i1d i1dVar, Context context) {
        super(context);
        this.I = i1dVar;
        this.H = cyb.Y(bm.M(22.0f), i1dVar.getThemedColor(cyb.X5));
    }

    @Override // rm3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(cyb.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
