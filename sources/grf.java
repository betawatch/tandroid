// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class grf extends dn3 {
    public final ShapeDrawable K;
    public final /* synthetic */ wrf L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grf(wrf wrfVar, Context context) {
        super(context);
        this.L = wrfVar;
        this.K = yle.Z(nm.M(22.0f), wrfVar.getThemedColor(yle.X5));
    }

    @Override // dn3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(yle.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
