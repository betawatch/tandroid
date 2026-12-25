// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class icd extends hq3 {
    public final ShapeDrawable K;
    public final /* synthetic */ ycd L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public icd(ycd ycdVar, Context context) {
        super(context);
        this.L = ycdVar;
        this.K = d7c.Z(cn.M(22.0f), ycdVar.getThemedColor(d7c.X5));
    }

    @Override // hq3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(d7c.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
