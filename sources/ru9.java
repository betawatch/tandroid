// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ru9 extends jl0 {
    public final RectF j0;

    public ru9(su9 su9Var) {
        super(su9Var, su9Var, su9Var);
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
        t29.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
