// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
