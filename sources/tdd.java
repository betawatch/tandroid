// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tdd extends jq3 {
    public final ShapeDrawable K;
    public final /* synthetic */ ied L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(ied iedVar, Context context) {
        super(context);
        this.L = iedVar;
        this.K = l8c.Z(cn.M(22.0f), iedVar.getThemedColor(l8c.X5));
    }

    @Override // jq3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(l8c.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
