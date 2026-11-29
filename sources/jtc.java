// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class jtc extends el3 {
    public final ShapeDrawable H;
    public final /* synthetic */ ytc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jtc(ytc ytcVar, Context context) {
        super(context);
        this.I = ytcVar;
        this.H = brb.b0(hm.L(22.0f), ytcVar.getThemedColor(brb.d6));
    }

    @Override // el3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(brb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
