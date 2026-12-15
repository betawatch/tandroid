// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k0d extends qm3 {
    public final ShapeDrawable H;
    public final /* synthetic */ z0d I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0d(z0d z0dVar, Context context) {
        super(context);
        this.I = z0dVar;
        this.H = vxb.Y(bm.M(22.0f), z0dVar.getThemedColor(vxb.X5));
    }

    @Override // qm3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(vxb.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
