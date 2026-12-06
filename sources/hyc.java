// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hyc extends am3 {
    public final ShapeDrawable H;
    public final /* synthetic */ wyc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hyc(wyc wycVar, Context context) {
        super(context);
        this.I = wycVar;
        this.H = svb.b0(ul.M(22.0f), wycVar.getThemedColor(svb.d6));
    }

    @Override // am3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(svb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
