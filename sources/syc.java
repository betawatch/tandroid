// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class syc extends dm3 {
    public final ShapeDrawable H;
    public final /* synthetic */ hzc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public syc(hzc hzcVar, Context context) {
        super(context);
        this.I = hzcVar;
        this.H = jwb.b0(am.M(22.0f), hzcVar.getThemedColor(jwb.d6));
    }

    @Override // dm3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(jwb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
