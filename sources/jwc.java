// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class jwc extends vl3 {
    public final ShapeDrawable H;
    public final /* synthetic */ ywc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jwc(ywc ywcVar, Context context) {
        super(context);
        this.I = ywcVar;
        this.H = wtb.b0(pl.M(22.0f), ywcVar.getThemedColor(wtb.d6));
    }

    @Override // vl3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(wtb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
