// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class jwc extends ul3 {
    public final ShapeDrawable H;
    public final /* synthetic */ ywc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jwc(ywc ywcVar, Context context) {
        super(context);
        this.I = ywcVar;
        this.H = xtb.b0(ol.M(22.0f), ywcVar.getThemedColor(xtb.d6));
    }

    @Override // ul3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(xtb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
