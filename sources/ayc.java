// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ayc extends ul3 {
    public final ShapeDrawable H;
    public final /* synthetic */ pyc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayc(pyc pycVar, Context context) {
        super(context);
        this.I = pycVar;
        this.H = lvb.b0(pl.M(22.0f), pycVar.getThemedColor(lvb.d6));
    }

    @Override // ul3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(lvb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
