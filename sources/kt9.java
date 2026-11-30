// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kt9 extends jl0 {
    public final RectF j0;

    public kt9(lt9 lt9Var) {
        super(lt9Var, lt9Var, lt9Var);
        this.j0 = new RectF();
    }

    @Override // jl0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.S.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.j0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        m19.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
