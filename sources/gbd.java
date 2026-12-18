// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gbd extends ep3 {
    public final ShapeDrawable K;
    public final /* synthetic */ vbd L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gbd(vbd vbdVar, Context context) {
        super(context);
        this.L = vbdVar;
        this.K = j6c.Y(cm.M(22.0f), vbdVar.getThemedColor(j6c.X5));
    }

    @Override // ep3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(j6c.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
