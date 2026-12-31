// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gzf extends ml3 {
    public final ShapeDrawable K;
    public final /* synthetic */ wzf L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gzf(wzf wzfVar, Context context) {
        super(context);
        this.L = wzfVar;
        this.K = ave.Z(pm.M(22.0f), wzfVar.getThemedColor(ave.X5));
    }

    @Override // ml3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(ave.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
