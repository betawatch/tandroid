// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class kuc extends jk3 {
    public final ShapeDrawable H;
    public final /* synthetic */ zuc I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kuc(zuc zucVar, Context context) {
        super(context);
        this.I = zucVar;
        this.H = xrb.b0(hl.M(22.0f), zucVar.getThemedColor(xrb.d6));
    }

    @Override // jk3, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.H;
            shapeDrawable.getPaint().setColor(this.I.getThemedColor(xrb.d6));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
