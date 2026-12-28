// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mnf extends cn3 {
    public final ShapeDrawable K;
    public final /* synthetic */ cof L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mnf(cof cofVar, Context context) {
        super(context);
        this.L = cofVar;
        this.K = aje.Z(nm.M(22.0f), cofVar.getThemedColor(aje.X5));
    }

    @Override // cn3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(aje.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
