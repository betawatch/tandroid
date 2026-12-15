// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v0d extends rm3 {
    public final ShapeDrawable H;
    public final /* synthetic */ k1d I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0d(k1d k1dVar, Context context) {
        super(context);
        this.I = k1dVar;
        this.H = eyb.Y(bm.M(22.0f), k1dVar.getThemedColor(eyb.X5));
    }

    @Override // rm3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(eyb.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
