// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class d4d extends rm3 {
    public final ShapeDrawable H;
    public final /* synthetic */ s4d I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4d(s4d s4dVar, Context context) {
        super(context);
        this.I = s4dVar;
        this.H = p0c.Z(bm.M(22.0f), s4dVar.getThemedColor(p0c.X5));
    }

    @Override // rm3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(p0c.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
