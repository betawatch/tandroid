// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lve extends bq3 {
    public final ShapeDrawable K;
    public final /* synthetic */ bwe L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lve(bwe bweVar, Context context) {
        super(context);
        this.L = bweVar;
        this.K = fqd.Z(an.M(22.0f), bweVar.getThemedColor(fqd.X5));
    }

    @Override // bq3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(fqd.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
