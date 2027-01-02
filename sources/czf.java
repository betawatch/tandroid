// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class czf extends gk3 {
    public final ShapeDrawable K;
    public final /* synthetic */ szf L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czf(szf szfVar, Context context) {
        super(context);
        this.L = szfVar;
        this.K = eve.Z(pm.M(22.0f), szfVar.getThemedColor(eve.X5));
    }

    @Override // gk3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(eve.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
